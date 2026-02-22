package com.security.StandardSecurity.config;

import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;
import com.security.StandardSecurity.entity.User;
import com.security.StandardSecurity.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.MediaType;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.OAuth2AuthorizationServerConfiguration;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.annotation.web.configurers.oauth2.server.authorization.OAuth2AuthorizationServerConfigurer;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.core.oidc.OidcUserInfo;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.server.authorization.client.InMemoryRegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.settings.AuthorizationServerSettings;
import org.springframework.security.oauth2.server.authorization.settings.ClientSettings;
import org.springframework.security.oauth2.server.authorization.settings.TokenSettings;
import org.springframework.security.oauth2.server.authorization.token.JwtEncodingContext;
import org.springframework.security.oauth2.server.authorization.token.OAuth2TokenCustomizer;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.LoginUrlAuthenticationEntryPoint;
import org.springframework.security.web.util.matcher.MediaTypeRequestMatcher;

import java.time.Duration;
import java.util.*;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final AuthService authService;
    private final JWKSource<SecurityContext> jwkSource;
    private final UserDetailsService userDetailsService;

    private final String REACT_LOGIN_URL = "http://localhost:5173/login";

    @Bean
    @Order(1)
    public SecurityFilterChain authServerChain(HttpSecurity http, ClientPropertiesConfig clientPropertiesConfig) throws Exception {

        // 1. Manually instantiate the Configurer using a private method
        OAuth2AuthorizationServerConfigurer authorizationServerConfigurer = getOAuth2Configurer(clientPropertiesConfig);

        // 2. Tell Spring Security to use this configurer
        http
                .securityMatcher(authorizationServerConfigurer.getEndpointsMatcher())
                .authorizeHttpRequests(authorize -> authorize.anyRequest().authenticated())
                .csrf(csrf -> csrf.ignoringRequestMatchers(authorizationServerConfigurer.getEndpointsMatcher()));

        http.apply(authorizationServerConfigurer);

        // 3. Redirect unauthenticated users to React custom login page
        http
                .exceptionHandling(exceptions -> exceptions
                        .defaultAuthenticationEntryPointFor(
                                new LoginUrlAuthenticationEntryPoint(REACT_LOGIN_URL),
                                new MediaTypeRequestMatcher(MediaType.TEXT_HTML)
                        )
                )
                .cors(Customizer.withDefaults());

        return http.build();
    }

    private OAuth2AuthorizationServerConfigurer getOAuth2Configurer(ClientPropertiesConfig clientPropertiesConfig) {
        OAuth2AuthorizationServerConfigurer configurer = new OAuth2AuthorizationServerConfigurer();

        // Configure OIDC Claims
        configurer.oidc(oidc -> oidc
                .userInfoEndpoint(userInfo -> userInfo.userInfoMapper(context -> {
                    String principal = context.getAuthorization().getPrincipalName();
                    User user = authService.getUserByUsername(principal);
                    Map<String, Object> claims = new HashMap<>();
                    Optional.ofNullable(user).ifPresent(u -> {
                        claims.put("exp_min", clientPropertiesConfig.getTokenExpirationMin());
                        claims.put("sub", principal);
                        claims.put("preferred_username", u.getUsername());
                        claims.put("email", u.getEmail());
                        claims.put("userTypeId", u.getUserTypeId());
                        claims.put("roles", authService.getRole(u));
                        claims.put("features", authService.getFeatures(u));
                    });
                    return new OidcUserInfo(claims);
                }))
        );
        return configurer;
    }


@Bean
@Order(2)
public SecurityFilterChain formLoginChain(HttpSecurity http) throws Exception {
    http
            .headers(headers -> headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin))
            .authorizeHttpRequests(authz -> authz
                    .requestMatchers("/logout", "/error/**", "/js/**", "/css/**", "/login").permitAll()
                    .anyRequest().authenticated()
            )
            .formLogin(form -> form
                    .loginPage("/login")
                    .loginProcessingUrl("/login")

                    //  Redirect to React dashboard on success
                    // The 'true' forces it to always go here, ignoring any previously requested URLs
                    .defaultSuccessUrl("http://localhost:5173/dashboard", true)

                    // Redirects back to React login with an error flag on failure
                    .failureUrl(REACT_LOGIN_URL + "?error=true")
                    .permitAll()
            )
            .exceptionHandling(exceptions -> exceptions
                    .authenticationEntryPoint(new LoginUrlAuthenticationEntryPoint(REACT_LOGIN_URL))
            )
            .logout(Customizer.withDefaults())
            .userDetailsService(userDetailsService)
            .cors(Customizer.withDefaults())
            .csrf(AbstractHttpConfigurer::disable);

    return http.build();
}

    @Bean
    public JwtAuthenticationConverter jwtAuthenticationConverter() {
        JwtGrantedAuthoritiesConverter defaultConverter = new JwtGrantedAuthoritiesConverter();

        JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
        converter.setJwtGrantedAuthoritiesConverter(jwt -> {
            Collection<GrantedAuthority> authorities = new ArrayList<>(defaultConverter.convert(jwt));
            Object featuresClaim = jwt.getClaims().get("features");
            if (featuresClaim instanceof Collection<?>) {
                ((Collection<?>) featuresClaim).forEach(f -> authorities.add(new SimpleGrantedAuthority(f.toString())));
            }
            Object rolesClaim = jwt.getClaims().get("roles");
            if (rolesClaim instanceof Collection<?>) {
                ((Collection<?>) rolesClaim)
                        .forEach(r -> authorities.add(new SimpleGrantedAuthority("ROLE_" + r.toString())));
            }
            return authorities;
        });
        return converter;
    }

    @Bean
    public OAuth2TokenCustomizer<JwtEncodingContext> jwtCustomizer(AuthService authService,
                                                                   ClientPropertiesConfig clientPropertiesConfig) {
        return context -> {
            if (context.getTokenType().getValue().equals("access_token")) {
                Authentication principal = context.getPrincipal();
                String username = principal.getName();
                Optional.ofNullable(authService.getUserByUsername(username)).ifPresent(user -> {
                    JwtClaimsSet.Builder claims = context.getClaims();
                    claims.claim("roles", authService.getRole(user));
                    claims.claim("features", authService.getFeatures(user));
                    claims.claim("sub", principal);
                    claims.claim("preferred_username", user.getUsername());
                    claims.claim("exp_min", clientPropertiesConfig.getTokenExpirationMin());
                    if (user.getEmail() != null) {
                        claims.claim("email", user.getEmail());
                    }
                });
            }
        };
    }

    @Bean
    public JwtDecoder jwtDecoder() {
        return OAuth2AuthorizationServerConfiguration.jwtDecoder(jwkSource);
    }

    @Bean
    public RegisteredClientRepository registeredClientRepository(ClientPropertiesConfig clientPropertiesConfig) {
        List<RegisteredClient> clients = new ArrayList<>();

        for (ClientPropertiesConfig.Client client : clientPropertiesConfig.getClients()) {
            RegisteredClient.Builder builder = RegisteredClient.withId(UUID.randomUUID().toString())
                    .clientId(client.getClientId())
                    .clientAuthenticationMethod(ClientAuthenticationMethod.NONE)
                    .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
                    .tokenSettings(TokenSettings.builder()
                            .accessTokenTimeToLive(Duration.ofMinutes(clientPropertiesConfig.getTokenExpirationMin()))
                            .build())
                    .clientSettings(ClientSettings.builder().requireAuthorizationConsent(false).build());
            client.getRedirectUris().forEach(builder::redirectUri);
            client.getPostLogoutUris().forEach(builder::postLogoutRedirectUri);
            client.getScopes().forEach(builder::scope);
            clients.add(builder.build());
        }

        return new InMemoryRegisteredClientRepository(clients);
    }

    @Bean
    public AuthorizationServerSettings authorizationServerSettings() {
        return AuthorizationServerSettings.builder()
                .build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }
}