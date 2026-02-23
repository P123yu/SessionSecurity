////package com.auth.AuthServer.config;
////
////import com.nimbusds.jose.jwk.JWKSet;
////import com.nimbusds.jose.jwk.RSAKey;
////import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
////import com.nimbusds.jose.jwk.source.JWKSource;
////import com.nimbusds.jose.proc.SecurityContext;
////import com.security.StandardSecurity.config.ClientPropertiesConfig;
////import com.security.StandardSecurity.service.AuthService;
////import jakarta.servlet.http.HttpServletRequest;
////import lombok.RequiredArgsConstructor;
////import org.jspecify.annotations.NonNull;
////import org.springframework.context.annotation.Bean;
////import org.springframework.context.annotation.Configuration;
////import org.springframework.core.annotation.Order;
////import org.springframework.http.MediaType;
////import org.springframework.lang.Nullable;
////import org.springframework.security.authentication.AuthenticationProvider;
////import org.springframework.security.config.Customizer;
////import org.springframework.security.config.annotation.web.builders.HttpSecurity;
////import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
////import org.springframework.security.config.annotation.web.configuration.OAuth2AuthorizationServerConfiguration;
////import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
////import org.springframework.security.config.annotation.web.configurers.oauth2.server.authorization.OAuth2AuthorizationServerConfigurer;
////import org.springframework.security.core.Authentication;
////import org.springframework.security.core.AuthenticationException;
////import org.springframework.security.core.GrantedAuthority;
////import org.springframework.security.core.userdetails.User;
////import org.springframework.security.core.userdetails.UserDetails;
////import org.springframework.security.core.userdetails.UserDetailsService;
////import org.springframework.security.crypto.keygen.Base64StringKeyGenerator;
////import org.springframework.security.crypto.keygen.StringKeyGenerator;
////import org.springframework.security.oauth2.core.*;
////import org.springframework.security.oauth2.core.endpoint.OAuth2ParameterNames;
////import org.springframework.security.oauth2.core.oidc.OidcScopes;
////import org.springframework.security.oauth2.core.oidc.OidcUserInfo;
////import org.springframework.security.oauth2.core.oidc.endpoint.OidcParameterNames;
////import org.springframework.security.oauth2.jwt.JwtClaimsSet;
////import org.springframework.security.oauth2.jwt.JwtDecoder;
////import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
////import org.springframework.security.oauth2.server.authorization.OAuth2TokenType;
////import org.springframework.security.oauth2.server.authorization.authentication.OAuth2ClientAuthenticationToken;
////import org.springframework.security.oauth2.server.authorization.client.InMemoryRegisteredClientRepository;
////import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
////import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
////import org.springframework.security.oauth2.server.authorization.settings.AuthorizationServerSettings;
////import org.springframework.security.oauth2.server.authorization.settings.ClientSettings;
////import org.springframework.security.oauth2.server.authorization.token.*;
////import org.springframework.security.provisioning.InMemoryUserDetailsManager;
////import org.springframework.security.web.SecurityFilterChain;
////import org.springframework.security.web.authentication.AuthenticationConverter;
////import org.springframework.security.web.authentication.LoginUrlAuthenticationEntryPoint;
////import org.springframework.security.web.util.matcher.MediaTypeRequestMatcher;
////import org.springframework.util.StringUtils;
////
////import java.security.KeyPair;
////import java.security.KeyPairGenerator;
////import java.security.interfaces.RSAPrivateKey;
////import java.security.interfaces.RSAPublicKey;
////import java.time.Clock;
////import java.time.Instant;
////import java.util.*;
////
////@Configuration
////@EnableWebSecurity
////@RequiredArgsConstructor
////public class SecurityConfig {
////
////    private final AuthService authService;
////    private final JWKSource<SecurityContext> jwkSource;
////
////    private final String REACT_LOGIN_URL = "http://localhost:5173/login";
////
////    @Bean
////    @Order(1)
////    public SecurityFilterChain authServerChain(HttpSecurity http,RegisteredClientRepository registeredClientRepository) throws Exception {
////        // 1. Instantiate the configurer
////        OAuth2AuthorizationServerConfigurer authServerConfigurer = new OAuth2AuthorizationServerConfigurer();
////
////        // 2. Map OAuth2 endpoints and apply OIDC
////        http
////                .securityMatcher(authServerConfigurer.getEndpointsMatcher())
////                .with(authServerConfigurer, (authorizationServer) ->
////                        authorizationServer
////                                .clientAuthentication(authentication->{
////                                    authentication.authenticationConverter(new PublicClientRefreshTokenAuthenticationConverter());
////                                    authentication.authenticationProvider(new PublicClientRefreshProvider(registeredClientRepository));
////                                })
////                                .tokenGenerator(tokenGenerator())
////                                .oidc(Customizer.withDefaults()) // Enable OpenID Connect 1.0
////                )
////                .authorizeHttpRequests((authorize) ->
////                        authorize.anyRequest().authenticated()
////                )
////                // 3. Redirect to React login for OAuth2 flows
////                .exceptionHandling((exceptions) -> exceptions
////                        .defaultAuthenticationEntryPointFor(
////                                new LoginUrlAuthenticationEntryPoint(REACT_LOGIN_URL),
////                                new MediaTypeRequestMatcher(MediaType.TEXT_HTML)
////                        )
////                )
////                // Accept access tokens for User Info / Client Registration
////                .oauth2ResourceServer(resourceServer -> resourceServer.jwt(Customizer.withDefaults()));
////
////        return http.build();
////    }
////
////
////    private OAuth2AuthorizationServerConfigurer getOAuth2Configurer(ClientPropertiesConfig clientPropertiesConfig) {
////        OAuth2AuthorizationServerConfigurer configurer = new OAuth2AuthorizationServerConfigurer();
////
////        // Configure OIDC Claims
////        configurer.oidc(oidc -> oidc
////                .userInfoEndpoint(userInfo -> userInfo.userInfoMapper(context -> {
////                    String principal = context.getAuthorization().getPrincipalName();
////                    User user = authService.getUserByUsername(principal);
////                    Map<String, Object> claims = new HashMap<>();
////                    Optional.ofNullable(user).ifPresent(u -> {
////                        claims.put("exp_min", clientPropertiesConfig.getTokenExpirationMin());
////                        claims.put("sub", principal);
////                        claims.put("preferred_username", u.getUsername());
////                        claims.put("email", u.getEmail());
////                        claims.put("userTypeId", u.getUserTypeId());
////                        claims.put("roles", authService.getRoles(u));
////                        claims.put("features", authService.getFeatures(u));
////                    });
////                    return new OidcUserInfo(claims);
////                }))
////        );
////        return configurer;
////    }
////
//////    @Bean
//////    @Order(2)
//////    public SecurityFilterChain customSecurityFilterChain(HttpSecurity http) throws Exception {
//////        http
//////                .authorizeHttpRequests((authorize) -> authorize
//////                        .anyRequest().authenticated()
//////                )
////////                // Redirect to React login for standard app access
////////                .exceptionHandling((exceptions) -> exceptions
////////                        .authenticationEntryPoint(new LoginUrlAuthenticationEntryPoint(REACT_LOGIN_URL))
////////                )
//////                .formLogin(Customizer.withDefaults())
//////                .cors(Customizer.withDefaults());
//////
//////        return http.build();
//////    }
////
////
////@Bean
////@Order(2)
////public SecurityFilterChain formLoginChain(HttpSecurity http) throws Exception {
////    http
////            .headers(headers -> headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin))
////            .authorizeHttpRequests(authz -> authz
////                    .requestMatchers("/logout", "/error/**", "/js/**", "/css/**").permitAll()
////                    .anyRequest().authenticated()
////            )
////            .formLogin(form -> form
////                    .loginPage(REACT_LOGIN_URL) // Tell Spring the login page is on React
////                    .loginProcessingUrl("/login")
////                    // REMOVED .defaultSuccessUrl()!
////                    // Let Spring automatically redirect back to /oauth2/authorize after login
////                    .failureUrl(REACT_LOGIN_URL + "?error=true")
////                    .permitAll()
////            )
////            .exceptionHandling(exceptions -> exceptions
////                    .authenticationEntryPoint(new LoginUrlAuthenticationEntryPoint(REACT_LOGIN_URL))
////            )
////            .logout(Customizer.withDefaults())
////            .userDetailsService(userDetailsService)
////            .cors(Customizer.withDefaults())
////            .csrf(AbstractHttpConfigurer::disable);
////
////    return http.build();
////}
////
////
//////
//////    @Bean
//////    public UserDetailsService userDetailsService() {
//////        UserDetails user= User.withDefaultPasswordEncoder()
//////                .username("user")
//////                .password("password")
//////                .roles("USER")
//////                .build();
//////        return new InMemoryUserDetailsManager(user);
//////    }
////
////
////    @Bean
////    public RegisteredClientRepository registeredClientRepository() {
//////        RegisteredClient registeredClient = RegisteredClient.withId(UUID.randomUUID().toString())
//////                .clientId("public-client")
//////                .clientSecret("secret")
//////                .clientAuthenticationMethod(ClientAuthenticationMethod.NONE)  // authorization + PKCE
//////                .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
//////                .authorizationGrantType(AuthorizationGrantType.REFRESH_TOKEN)
//////                .redirectUri("http://127.0.0.1:8081/login/oauth2/code/public-client")
//////                .postLogoutRedirectUri("http://127.0.0.1:8080")
//////                .scope(OidcScopes.OPENID)
//////                .scope(OidcScopes.PROFILE)
//////                .clientSettings(ClientSettings.builder().requireAuthorizationConsent(true).build()).build();
//////
//////        return new InMemoryRegisteredClientRepository(registeredClient);
////
////        RegisteredClient registeredClient = RegisteredClient.withId(UUID.randomUUID().toString())
////                .clientId("public-client")
////                .clientAuthenticationMethod(ClientAuthenticationMethod.NONE)
////                .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
////                .authorizationGrantType(AuthorizationGrantType.REFRESH_TOKEN)
////                .redirectUri("http://127.0.0.1:8081/login/oauth2/code/public-client")
////                .scope(OidcScopes.OPENID)
////                .scope(OidcScopes.PROFILE)
////                .clientSettings(ClientSettings.builder()
////                        .requireAuthorizationConsent(true)
////                        .requireProofKey(true)   // PKCE REQUIRED for public clients
////                        .build())
////                .build();
////        return new InMemoryRegisteredClientRepository(registeredClient);
////
////    }
////
////
////    @Bean
////    public JWKSource<SecurityContext> jwkSource() {
////        KeyPair keyPair = generateKeyPair();
////        RSAPublicKey publicKey = (RSAPublicKey) keyPair.getPublic();
////        RSAPrivateKey privateKey = (RSAPrivateKey) keyPair.getPrivate();
////
////        RSAKey build=new RSAKey.Builder(publicKey)
////                .privateKey(privateKey)
////                .keyID(UUID.randomUUID().toString())
////                .build();
////
////        JWKSet jwkSet = new JWKSet(build);
////        return new ImmutableJWKSet<>(jwkSet);
////    }
////
////
////    private static KeyPair generateKeyPair() {
////        KeyPair keyPair ;
////        try {
////            java.security.KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
////            keyPairGenerator.initialize(2048);
////            keyPair = keyPairGenerator.generateKeyPair();
////
////        }
////        catch (Exception exception){
////            throw new RuntimeException("failed to generate keypair");
////        }
////        return keyPair;
////    }
////
////
////    @Bean
////    public JwtDecoder jwtDecoder(JWKSource<SecurityContext> jwkSource) {
////        return OAuth2AuthorizationServerConfiguration.jwtDecoder(jwkSource);
////    }
////
////    @Bean
////    public AuthorizationServerSettings authorizationServerSettings(){
////        return AuthorizationServerSettings.builder()
////                .authorizationEndpoint("/oauth/authorize").build();
////    }
////
////
////    // refresh token
////
////
//////    OAuth2TokenCustomizer<JwtEncodingContext> customizer(){
//////        return context -> {
//////            if(context.getTokenType().getValue().equals(OidcParameterNames.ID_TOKEN)){
//////                Authentication principal = context.getPrincipal();
//////                Set<String> authorities = new HashSet<>();
//////                for(GrantedAuthority grantedAuthority : principal.getAuthorities()){
//////                    authorities.add(grantedAuthority.getAuthority());
//////                }
//////                context.getClaims().claim("authorities", authorities);
//////            }
//////        };
//////    }
////
////    @Bean
////    public JwtAuthenticationConverter jwtAuthenticationConverter() {
////        JwtGrantedAuthoritiesConverter defaultConverter = new JwtGrantedAuthoritiesConverter();
////
////        JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
////        converter.setJwtGrantedAuthoritiesConverter(jwt -> {
////            Collection<GrantedAuthority> authorities = new ArrayList<>(defaultConverter.convert(jwt));
////            Object featuresClaim = jwt.getClaims().get("features");
////            if (featuresClaim instanceof Collection<?>) {
////                ((Collection<?>) featuresClaim).forEach(f -> authorities.add(new SimpleGrantedAuthority(f.toString())));
////            }
////            Object rolesClaim = jwt.getClaims().get("roles");
////            if (rolesClaim instanceof Collection<?>) {
////                ((Collection<?>) rolesClaim)
////                        .forEach(r -> authorities.add(new SimpleGrantedAuthority("ROLE_" + r.toString())));
////            }
////            return authorities;
////        });
////        return converter;
////    }
////
////
////    @Bean
////    public OAuth2TokenCustomizer<JwtEncodingContext> jwtCustomizer(AuthService authService,
////                                                                   ClientPropertiesConfig clientPropertiesConfig) {
////        return context -> {
////            if (context.getTokenType().getValue().equals("access_token")) {
////                Authentication principal = context.getPrincipal();
////                String username = principal.getName();
////                Optional.ofNullable(authService.getUserByUsername(username)).ifPresent(user -> {
////                    JwtClaimsSet.Builder claims = context.getClaims();
////                    claims.claim("roles", authService.getRoles(user));
////                    claims.claim("features", authService.getFeatures(user));
////                    claims.claim("sub", principal);
////                    claims.claim("preferred_username", user.getUsername());
////                    claims.claim("exp_min", clientPropertiesConfig.getTokenExpirationMin());
////                    if (user.getEmail() != null) {
////                        claims.claim("email", user.getEmail());
////                    }
////                });
////            }
////        };
////    }
////
////
////
////    OAuth2TokenGenerator<?> tokenGenerator(){
////        JwtGenerator jwtGenerator = new JwtGenerator(new NimbusJwtEncoder(
////                jwkSource()
////        ));
////
////        jwtGenerator.setJwtCustomizer(customizer());
////        OAuth2TokenGenerator<OAuth2RefreshToken> refreshTokenOAuth2TokenGenerator= new CustomOAuth2RefreshTokenGenerator();
////
////        return new DelegatingOAuth2TokenGenerator(jwtGenerator, refreshTokenOAuth2TokenGenerator);
////    }
////
////
////
////
////    public static final class CustomOAuth2RefreshTokenGenerator implements OAuth2TokenGenerator<OAuth2RefreshToken> {
////        private final StringKeyGenerator refreshTokenGenerator = new Base64StringKeyGenerator(Base64.getUrlEncoder().withoutPadding(), 96);
////        private final Clock clock = Clock.systemUTC();
////
////        public CustomOAuth2RefreshTokenGenerator() {}
////
////        @Nullable
////        public OAuth2RefreshToken generate(OAuth2TokenContext context) {
////            if (!OAuth2TokenType.REFRESH_TOKEN.equals(context.getTokenType())) {
////                return null;
////            }else {
////                Instant issuedAt = this.clock.instant();
////                Instant expiresAt = issuedAt.plus(context.getRegisteredClient().getTokenSettings().getRefreshTokenTimeToLive());
////                return new OAuth2RefreshToken(this.refreshTokenGenerator.generateKey(), issuedAt, expiresAt);
////            }
////        }
////    }
////
////
////    // define provider so that we can generate access token from refresh token
////
////    private static final class PublicClientRefreshTokenAuthentication extends OAuth2ClientAuthenticationToken{
////
////        public PublicClientRefreshTokenAuthentication(String clientId) {
////            super(clientId,ClientAuthenticationMethod.NONE,null,null);
////        }
////
////        public PublicClientRefreshTokenAuthentication(RegisteredClient registeredClient) {
////            super(registeredClient, ClientAuthenticationMethod.NONE, null);
////        }
////    }
////
////
////
////    // create authentication converter now
////
////    // create authentication converter now
////    private static final class PublicClientRefreshTokenAuthenticationConverter implements AuthenticationConverter {
////        @Override
////        public @org.jspecify.annotations.Nullable Authentication convert(HttpServletRequest request) {
////
////            // 1. FIXED: Look for GRANT_TYPE instead of ACCESS_TOKEN
////            String grantType = request.getParameter(OAuth2ParameterNames.GRANT_TYPE);
////
////            // 2. FIXED: Flip the equals check to prevent NullPointerException if grantType is null
////            if (!AuthorizationGrantType.REFRESH_TOKEN.getValue().equals(grantType)) {
////                return null;
////            }
////
////            String clientId = request.getParameter(OAuth2ParameterNames.CLIENT_ID);
////            if (!StringUtils.hasText(clientId)) {
////                return null;
////            }
////
////            return new PublicClientRefreshTokenAuthentication(clientId);
////        }
////    }
////
////
////    // create provider
////
////    private final class PublicClientRefreshProvider implements AuthenticationProvider {
////
////        private final RegisteredClientRepository registeredClientRepository;
////
////        public PublicClientRefreshProvider(RegisteredClientRepository registeredClientRepository) {
////            this.registeredClientRepository = registeredClientRepository;
////        }
////
////        @Override
////        public Authentication authenticate(@NonNull Authentication authentication) throws AuthenticationException {
////
////            PublicClientRefreshTokenAuthentication auth =
////                    (PublicClientRefreshTokenAuthentication) authentication;
////
////            if (!ClientAuthenticationMethod.NONE.equals(auth.getClientAuthenticationMethod())) {
////                return null;
////            }
////
////            String clientId = Objects.requireNonNull(auth.getPrincipal()).toString();
////
////            RegisteredClient registeredClient =
////                    registeredClientRepository.findByClientId(clientId);
////
////            if (registeredClient == null) {
////                throw new OAuth2AuthenticationException(
////                        new OAuth2Error(OAuth2ErrorCodes.INVALID_CLIENT, "client is not valid", null)
////                );
////            }
////
////            if (!registeredClient.getClientAuthenticationMethods()
////                    .contains(auth.getClientAuthenticationMethod())) {
////
////                throw new OAuth2AuthenticationException(
////                        new OAuth2Error(OAuth2ErrorCodes.INVALID_CLIENT,
////                                "authentication method is not registered with client",
////                                null)
////                );
////            }
////
////            return new PublicClientRefreshTokenAuthentication(registeredClient);
////        }
////
////        @Override
////        public boolean supports(Class<?> authentication) {
////            return PublicClientRefreshTokenAuthentication.class.isAssignableFrom(authentication);
////        }
////    }
////
////}
//
//
//
//package com.security.StandardSecurity.config;
//import com.nimbusds.jose.jwk.JWKSet;
//import com.nimbusds.jose.jwk.RSAKey;
//import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
//import com.nimbusds.jose.jwk.source.JWKSource;
//import com.nimbusds.jose.proc.SecurityContext;
//import com.security.StandardSecurity.service.AuthService;
//import jakarta.servlet.http.HttpServletRequest;
//import lombok.RequiredArgsConstructor;
//import org.jspecify.annotations.NonNull;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.core.annotation.Order;
//import org.springframework.http.MediaType;
//import org.springframework.lang.Nullable;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.AuthenticationProvider;
//import org.springframework.security.config.Customizer;
//import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configuration.OAuth2AuthorizationServerConfiguration;
//import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
//import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
//import org.springframework.security.config.annotation.web.configurers.oauth2.server.authorization.OAuth2AuthorizationServerConfigurer;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.AuthenticationException;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.keygen.Base64StringKeyGenerator;
//import org.springframework.security.crypto.keygen.StringKeyGenerator;
//import org.springframework.security.oauth2.core.*;
//import org.springframework.security.oauth2.core.endpoint.OAuth2ParameterNames;
//import org.springframework.security.oauth2.core.oidc.OidcScopes;
//import org.springframework.security.oauth2.core.oidc.OidcUserInfo;
//import org.springframework.security.oauth2.core.oidc.endpoint.OidcParameterNames;
//import org.springframework.security.oauth2.jwt.JwtClaimsSet;
//import org.springframework.security.oauth2.jwt.JwtDecoder;
//import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
//import org.springframework.security.oauth2.server.authorization.OAuth2TokenType;
//import org.springframework.security.oauth2.server.authorization.authentication.OAuth2ClientAuthenticationToken;
//import org.springframework.security.oauth2.server.authorization.client.InMemoryRegisteredClientRepository;
//import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
//import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
//import org.springframework.security.oauth2.server.authorization.settings.AuthorizationServerSettings;
//import org.springframework.security.oauth2.server.authorization.settings.ClientSettings;
//import org.springframework.security.oauth2.server.authorization.token.*;
//import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
//import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.authentication.AuthenticationConverter;
//import org.springframework.security.web.authentication.LoginUrlAuthenticationEntryPoint;
//import org.springframework.security.web.util.matcher.MediaTypeRequestMatcher;
//import org.springframework.util.StringUtils;
//import org.springframework.web.cors.CorsConfiguration;
//import org.springframework.web.cors.CorsConfigurationSource;
//import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
//
//import java.security.KeyPair;
//import java.security.KeyPairGenerator;
//import java.security.interfaces.RSAPrivateKey;
//import java.security.interfaces.RSAPublicKey;
//import java.time.Clock;
//import java.time.Instant;
//import java.util.*;
//
//@Configuration
//@EnableWebSecurity
//@RequiredArgsConstructor
//public class SecurityConfig {
//
//    private final AuthService authService;
//    private final ClientPropertiesConfig clientPropertiesConfig;
//
//    private final String REACT_LOGIN_URL = "http://localhost:5173/login";
//
//    // =========================================================
//    // 1. AUTHORIZATION SERVER CHAIN (Handles /oauth2/** endpoints)
//    // =========================================================
//    @Bean
//    @Order(1)
//    public SecurityFilterChain authServerChain(
//            HttpSecurity http,
//            RegisteredClientRepository registeredClientRepository,
//            OAuth2TokenGenerator<?> tokenGenerator) throws Exception {
//
//        OAuth2AuthorizationServerConfigurer authorizationServerConfigurer = new OAuth2AuthorizationServerConfigurer();
//
//        authorizationServerConfigurer
//                .clientAuthentication(authentication -> {
//                    authentication.authenticationConverter(new PublicClientRefreshTokenAuthenticationConverter());
//                    authentication.authenticationProvider(new PublicClientRefreshProvider(registeredClientRepository));
//                })
//                .tokenGenerator(tokenGenerator) // Wire the token generator properly
//                .oidc(oidc -> oidc
//                        .userInfoEndpoint(userInfo -> userInfo.userInfoMapper(context -> {
//                            String principal = context.getAuthorization().getPrincipalName();
//                            // FIX: Using authService as requested
//                            com.security.StandardSecurity.entity.User user = authService.getUserByUsername(principal);
//                            Map<String, Object> claims = new HashMap<>();
//
//                            Optional.ofNullable(user).ifPresent(u -> {
//                                claims.put("exp_min", clientPropertiesConfig.getTokenExpirationMin());
//                                claims.put("sub", principal);
//                                claims.put("preferred_username", u.getUsername());
//                                claims.put("email", u.getEmail());
//                                claims.put("userTypeId", u.getUserTypeId());
//                                claims.put("roles", authService.getRoles(u));
//                                claims.put("features", authService.getFeatures(u));
//                            });
//                            return new OidcUserInfo(claims);
//                        }))
//                );
//
//        http
//                .securityMatcher(authorizationServerConfigurer.getEndpointsMatcher())
//                .authorizeHttpRequests(authorize -> authorize.anyRequest().authenticated())
//                .csrf(csrf -> csrf.ignoringRequestMatchers(authorizationServerConfigurer.getEndpointsMatcher()))
//                .cors(Customizer.withDefaults()) // Uses the CorsConfigurationSource bean below
//                .exceptionHandling(exceptions -> exceptions
//                        .defaultAuthenticationEntryPointFor(
//                                new LoginUrlAuthenticationEntryPoint(REACT_LOGIN_URL),
//                                new MediaTypeRequestMatcher(MediaType.TEXT_HTML)
//                        )
//                )
//                .oauth2ResourceServer(resourceServer -> resourceServer.jwt(Customizer.withDefaults()));
//
//        http.apply(authorizationServerConfigurer);
//        return http.build();
//    }
//
//
//    // =========================================================
//    // 2. STANDARD APP SECURITY CHAIN (Handles form login)
//    // =========================================================
//    @Bean
//    @Order(2)
//    public SecurityFilterChain formLoginChain(HttpSecurity http, UserDetailsService userDetailsService) throws Exception {
//        http
//                .headers(headers -> headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin))
//                .authorizeHttpRequests(authz -> authz
//                        .requestMatchers("/logout", "/error/**", "/js/**", "/css/**").permitAll()
//                        .anyRequest().authenticated()
//                )
//                .cors(Customizer.withDefaults()) // Crucial for React
//                .csrf(AbstractHttpConfigurer::disable) // Disable CSRF for external React clients posting to /login
//                .formLogin(form -> form
//                        .loginProcessingUrl("/login")
//                        // IMPORTANT: For React AJAX login, return 200 OK instead of a 302 Redirect
//                        .successHandler((request, response, authentication) -> response.setStatus(200))
//                        .failureHandler((request, response, exception) -> response.setStatus(401))
//                        .permitAll()
//                )
//                .exceptionHandling(exceptions -> exceptions
//                        .authenticationEntryPoint(new LoginUrlAuthenticationEntryPoint(REACT_LOGIN_URL))
//                )
//                .logout(Customizer.withDefaults())
//                .userDetailsService(userDetailsService);
//
//        return http.build();
//    }
//
//    // =========================================================
//    // CORS CONFIGURATION (Crucial for React 5173 -> Spring 8080)
//    // =========================================================
//    @Bean
//    public CorsConfigurationSource corsConfigurationSource() {
//        CorsConfiguration config = new CorsConfiguration();
//        config.setAllowedOrigins(List.of("http://localhost:5173"));
//        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
//        config.setAllowedHeaders(List.of("*"));
//        config.setAllowCredentials(true); // REQUIRED to establish Spring Session!
//
//        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//        source.registerCorsConfiguration("/**", config);
//        return source;
//    }
//
//    // =========================================================
//    // DUMMY USERDETAILS (Remove if AuthService provides this)
//    // =========================================================
//    @Bean
//    public UserDetailsService userDetailsService() {
//        UserDetails user = User.withDefaultPasswordEncoder()
//                .username("user")
//                .password("password")
//                .roles("USER")
//                .build();
//        return new InMemoryUserDetailsManager(user);
//    }
//
//    // =========================================================
//    // OAUTH2 BEANS & CONFIGURATION
//    // =========================================================
//    @Bean
//    public RegisteredClientRepository registeredClientRepository() {
//        RegisteredClient registeredClient = RegisteredClient.withId(UUID.randomUUID().toString())
//                .clientId("public-client")
//                .clientAuthenticationMethod(ClientAuthenticationMethod.NONE)
//                .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
//                .authorizationGrantType(AuthorizationGrantType.REFRESH_TOKEN)
//                .redirectUri("http://127.0.0.1:8081/login/oauth2/code/public-client")
//                .redirectUri("http://localhost:5173/authorized") // Add React authorized URL!
//                .scope(OidcScopes.OPENID)
//                .scope(OidcScopes.PROFILE)
//                .clientSettings(ClientSettings.builder()
//                        .requireAuthorizationConsent(true)
//                        .requireProofKey(true)   // PKCE REQUIRED for public clients
//                        .build())
//                .build();
//        return new InMemoryRegisteredClientRepository(registeredClient);
//    }
//
//    @Bean
//    public JWKSource<SecurityContext> jwkSource() {
//        KeyPair keyPair = generateKeyPair();
//        RSAPublicKey publicKey = (RSAPublicKey) keyPair.getPublic();
//        RSAPrivateKey privateKey = (RSAPrivateKey) keyPair.getPrivate();
//
//        RSAKey build = new RSAKey.Builder(publicKey)
//                .privateKey(privateKey)
//                .keyID(UUID.randomUUID().toString())
//                .build();
//
//        return new ImmutableJWKSet<>(new JWKSet(build));
//    }
//
//    private static KeyPair generateKeyPair() {
//        try {
//            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
//            keyPairGenerator.initialize(2048);
//            return keyPairGenerator.generateKeyPair();
//        } catch (Exception exception) {
//            throw new RuntimeException("failed to generate keypair");
//        }
//    }
//
//    @Bean
//    public JwtDecoder jwtDecoder(JWKSource<SecurityContext> jwkSource) {
//        return OAuth2AuthorizationServerConfiguration.jwtDecoder(jwkSource);
//    }
//
//    @Bean
//    public AuthorizationServerSettings authorizationServerSettings() {
//        return AuthorizationServerSettings.builder()
//                .authorizationEndpoint("/oauth/authorize")
//                .build();
//    }
//
//    // =========================================================
//    // TOKEN CUSTOMIZATION
//    // =========================================================
//    @Bean
//    public OAuth2TokenCustomizer<JwtEncodingContext> jwtCustomizer() {
//        return context -> {
//            if (context.getTokenType().getValue().equals("access_token") ||
//                    context.getTokenType().getValue().equals(OidcParameterNames.ID_TOKEN)) {
//
//                Authentication principal = context.getPrincipal();
//                String username = principal.getName();
//
//                Optional.ofNullable(authService.getUserByUsername(username)).ifPresent(user -> {
//                    JwtClaimsSet.Builder claims = context.getClaims();
//                    claims.claim("roles", authService.getRoles(user));
//                    claims.claim("features", authService.getFeatures(user));
//
//                    // FIX: Must use string "username", not the Authentication object!
//                    claims.claim("sub", username);
//                    claims.claim("preferred_username", user.getUsername());
//                    claims.claim("exp_min", clientPropertiesConfig.getTokenExpirationMin());
//                    if (user.getEmail() != null) {
//                        claims.claim("email", user.getEmail());
//                    }
//                });
//            }
//        };
//    }
//
//    @Bean
//    public OAuth2TokenGenerator<?> tokenGenerator(JWKSource<SecurityContext> jwkSource, OAuth2TokenCustomizer<JwtEncodingContext> jwtCustomizer) {
//        JwtGenerator jwtGenerator = new JwtGenerator(new NimbusJwtEncoder(jwkSource));
//
//        // FIX: Properly wire the customizer bean
//        jwtGenerator.setJwtCustomizer(jwtCustomizer);
//
//        OAuth2TokenGenerator<OAuth2RefreshToken> refreshTokenOAuth2TokenGenerator = new CustomOAuth2RefreshTokenGenerator();
//
//        return new DelegatingOAuth2TokenGenerator(jwtGenerator, refreshTokenOAuth2TokenGenerator);
//    }
//
//    @Bean
//    public JwtAuthenticationConverter jwtAuthenticationConverter() {
//        JwtGrantedAuthoritiesConverter defaultConverter = new JwtGrantedAuthoritiesConverter();
//
//        JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
//        converter.setJwtGrantedAuthoritiesConverter(jwt -> {
//            Collection<GrantedAuthority> authorities = new ArrayList<>(defaultConverter.convert(jwt));
//            Object featuresClaim = jwt.getClaims().get("features");
//            if (featuresClaim instanceof Collection<?>) {
//                ((Collection<?>) featuresClaim).forEach(f -> authorities.add(new SimpleGrantedAuthority(f.toString())));
//            }
//            Object rolesClaim = jwt.getClaims().get("roles");
//            if (rolesClaim instanceof Collection<?>) {
//                ((Collection<?>) rolesClaim)
//                        .forEach(r -> authorities.add(new SimpleGrantedAuthority("ROLE_" + r.toString())));
//            }
//            return authorities;
//        });
//        return converter;
//    }
//
//    // =========================================================
//    // REFRESH TOKEN CUSTOM LOGIC
//    // =========================================================
//    public static final class CustomOAuth2RefreshTokenGenerator implements OAuth2TokenGenerator<OAuth2RefreshToken> {
//        private final StringKeyGenerator refreshTokenGenerator = new Base64StringKeyGenerator(Base64.getUrlEncoder().withoutPadding(), 96);
//        private final Clock clock = Clock.systemUTC();
//
//        @Nullable
//        public OAuth2RefreshToken generate(OAuth2TokenContext context) {
//            if (!OAuth2TokenType.REFRESH_TOKEN.equals(context.getTokenType())) {
//                return null;
//            } else {
//                Instant issuedAt = this.clock.instant();
//                Instant expiresAt = issuedAt.plus(context.getRegisteredClient().getTokenSettings().getRefreshTokenTimeToLive());
//                return new OAuth2RefreshToken(this.refreshTokenGenerator.generateKey(), issuedAt, expiresAt);
//            }
//        }
//    }
//
//    private static final class PublicClientRefreshTokenAuthentication extends OAuth2ClientAuthenticationToken {
//        public PublicClientRefreshTokenAuthentication(String clientId) {
//            super(clientId, ClientAuthenticationMethod.NONE, null, null);
//        }
//        public PublicClientRefreshTokenAuthentication(RegisteredClient registeredClient) {
//            super(registeredClient, ClientAuthenticationMethod.NONE, null);
//        }
//    }
//
//    private static final class PublicClientRefreshTokenAuthenticationConverter implements AuthenticationConverter {
//        @Override
//        public @org.jspecify.annotations.Nullable Authentication convert(HttpServletRequest request) {
//            String grantType = request.getParameter(OAuth2ParameterNames.GRANT_TYPE);
//            if (!AuthorizationGrantType.REFRESH_TOKEN.getValue().equals(grantType)) {
//                return null;
//            }
//            String clientId = request.getParameter(OAuth2ParameterNames.CLIENT_ID);
//            if (!StringUtils.hasText(clientId)) {
//                return null;
//            }
//            return new PublicClientRefreshTokenAuthentication(clientId);
//        }
//    }
//
//    private final class PublicClientRefreshProvider implements AuthenticationProvider {
//        private final RegisteredClientRepository registeredClientRepository;
//
//        public PublicClientRefreshProvider(RegisteredClientRepository registeredClientRepository) {
//            this.registeredClientRepository = registeredClientRepository;
//        }
//
//        @Override
//        public Authentication authenticate(@NonNull Authentication authentication) throws AuthenticationException {
//            PublicClientRefreshTokenAuthentication auth = (PublicClientRefreshTokenAuthentication) authentication;
//
//            if (!ClientAuthenticationMethod.NONE.equals(auth.getClientAuthenticationMethod())) {
//                return null;
//            }
//
//            String clientId = Objects.requireNonNull(auth.getPrincipal()).toString();
//            RegisteredClient registeredClient = registeredClientRepository.findByClientId(clientId);
//
//            if (registeredClient == null) {
//                throw new OAuth2AuthenticationException(new OAuth2Error(OAuth2ErrorCodes.INVALID_CLIENT, "client is not valid", null));
//            }
//            if (!registeredClient.getClientAuthenticationMethods().contains(auth.getClientAuthenticationMethod())) {
//                throw new OAuth2AuthenticationException(new OAuth2Error(OAuth2ErrorCodes.INVALID_CLIENT, "authentication method is not registered with client", null));
//            }
//            return new PublicClientRefreshTokenAuthentication(registeredClient);
//        }
//
//        @Override
//        public boolean supports(Class<?> authentication) {
//            return PublicClientRefreshTokenAuthentication.class.isAssignableFrom(authentication);
//        }
//    }
//
//    @Bean
//    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
//        return config.getAuthenticationManager();
//    }
//}


package com.security.StandardSecurity.config;

import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;
import com.security.StandardSecurity.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.MediaType;
import org.springframework.lang.Nullable;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.OAuth2AuthorizationServerConfiguration;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.config.annotation.web.configurers.oauth2.server.authorization.OAuth2AuthorizationServerConfigurer;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.keygen.Base64StringKeyGenerator;
import org.springframework.security.crypto.keygen.StringKeyGenerator;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.*;
import org.springframework.security.oauth2.core.endpoint.OAuth2ParameterNames;
import org.springframework.security.oauth2.core.oidc.OidcScopes;
import org.springframework.security.oauth2.core.oidc.OidcUserInfo;
import org.springframework.security.oauth2.core.oidc.endpoint.OidcParameterNames;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.security.oauth2.server.authorization.OAuth2TokenType;
import org.springframework.security.oauth2.server.authorization.authentication.OAuth2ClientAuthenticationToken;
import org.springframework.security.oauth2.server.authorization.client.InMemoryRegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.settings.AuthorizationServerSettings;
import org.springframework.security.oauth2.server.authorization.settings.ClientSettings;
import org.springframework.security.oauth2.server.authorization.token.*;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationConverter;
import org.springframework.security.web.authentication.LoginUrlAuthenticationEntryPoint;
import org.springframework.security.web.util.matcher.MediaTypeRequestMatcher;
import org.springframework.util.StringUtils;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.time.Clock;
import java.time.Instant;
import java.util.*;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final AuthService authService;
    private final ClientPropertiesConfig clientPropertiesConfig;

    private final String REACT_LOGIN_URL = "http://localhost:5173/login";

    // =========================================================
    // 1. AUTHORIZATION SERVER CHAIN (Handles /oauth2/** endpoints)
    // =========================================================
    @Bean
    @Order(1)
    public SecurityFilterChain authServerChain(
            HttpSecurity http,
            RegisteredClientRepository registeredClientRepository,
            OAuth2TokenGenerator<?> tokenGenerator) throws Exception {

        OAuth2AuthorizationServerConfigurer authorizationServerConfigurer = new OAuth2AuthorizationServerConfigurer();

        http
                .securityMatcher(authorizationServerConfigurer.getEndpointsMatcher())
                // FIXED: Using .with() syntax to prevent "securityBuilder cannot be null"
                .with(authorizationServerConfigurer, authorizationServer ->
                        authorizationServer
                                .clientAuthentication(authentication -> {
                                    authentication.authenticationConverter(new PublicClientRefreshTokenAuthenticationConverter());
                                    authentication.authenticationProvider(new PublicClientRefreshProvider(registeredClientRepository));
                                })
                                .tokenGenerator(tokenGenerator)
                                .oidc(oidc -> oidc
                                        .userInfoEndpoint(userInfo -> userInfo.userInfoMapper(context -> {
                                            String principal = context.getAuthorization().getPrincipalName();
                                            com.security.StandardSecurity.entity.User user = authService.getUserByUsername(principal);
                                            Map<String, Object> claims = new HashMap<>();

                                            Optional.ofNullable(user).ifPresent(u -> {
                                                claims.put("exp_min", clientPropertiesConfig.getTokenExpirationMin());
                                                claims.put("sub", principal);
                                                claims.put("preferred_username", u.getUsername());
                                                claims.put("email", u.getEmail());
                                                claims.put("userTypeId", u.getUserTypeId());
                                                claims.put("roles", authService.getRoles(u));
                                                claims.put("features", authService.getFeatures(u));
                                            });
                                            return new OidcUserInfo(claims);
                                        }))
                                )
                )
                .authorizeHttpRequests(authorize -> authorize.anyRequest().authenticated())
                .csrf(csrf -> csrf.ignoringRequestMatchers(authorizationServerConfigurer.getEndpointsMatcher()))
                .cors(Customizer.withDefaults())
                .exceptionHandling(exceptions -> exceptions
                        .defaultAuthenticationEntryPointFor(
                                new LoginUrlAuthenticationEntryPoint(REACT_LOGIN_URL),
                                new MediaTypeRequestMatcher(MediaType.TEXT_HTML)
                        )
                )
                // FIXED: Attach your custom Converter to interpret "features" and "roles" properly
                .oauth2ResourceServer(resourceServer -> resourceServer
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter()))
                );

        return http.build();
    }


    // =========================================================
    // 2. STANDARD APP SECURITY CHAIN (Handles form login & APIs)
    // =========================================================
    @Bean
    @Order(2)
    public SecurityFilterChain defaultSecurityChain(HttpSecurity http) throws Exception { // <-- Removed parameter here
        http
                .headers(headers -> headers.frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin))
                .authorizeHttpRequests(authz -> authz
                        .requestMatchers("/logout", "/error/**", "/js/**", "/css/**").permitAll()
                        .anyRequest().authenticated()
                )
                .cors(Customizer.withDefaults())
                .csrf(AbstractHttpConfigurer::disable)
                .formLogin(form -> form
                        .loginProcessingUrl("/login")
                        .successHandler((request, response, authentication) -> response.setStatus(200))
                        .failureHandler((request, response, exception) -> response.setStatus(401))
                        .permitAll()
                )
                .exceptionHandling(exceptions -> exceptions
                        .authenticationEntryPoint(new LoginUrlAuthenticationEntryPoint(REACT_LOGIN_URL))
                )
                .logout(Customizer.withDefaults())
                // .userDetailsService(userDetailsService) <-- ❌ REMOVE THIS LINE ❌
                .oauth2ResourceServer(resourceServer -> resourceServer
                        .jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter()))
                );

        return http.build();
    }

    // =========================================================
    // CORS CONFIGURATION (Crucial for React 5173 -> Spring)
    // =========================================================
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of("http://localhost:5173"));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

//    @Bean
//    public UserDetailsService userDetailsService() {
//        UserDetails user = User.withDefaultPasswordEncoder()
//                .username("user")
//                .password("password")
//                .roles("USER")
//                .build();
//        return new InMemoryUserDetailsManager(user);
//    }

    // =========================================================
    // OAUTH2 BEANS & CONFIGURATION
    // =========================================================
    @Bean
    public RegisteredClientRepository registeredClientRepository() {
        RegisteredClient registeredClient = RegisteredClient.withId(UUID.randomUUID().toString())
                .clientId("public-client")
                .clientAuthenticationMethod(ClientAuthenticationMethod.NONE)
                .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
                .authorizationGrantType(AuthorizationGrantType.REFRESH_TOKEN)
                .redirectUri("http://127.0.0.1:8081/login/oauth2/code/public-client")
                .redirectUri("http://localhost:5173/authorized")
                .scope(OidcScopes.OPENID)
                .scope(OidcScopes.PROFILE)
                .clientSettings(ClientSettings.builder()
                        .requireAuthorizationConsent(true)
                        .requireProofKey(true)   // PKCE REQUIRED
                        .build())
                .build();
        return new InMemoryRegisteredClientRepository(registeredClient);
    }

    @Bean
    public JWKSource<SecurityContext> jwkSource() {
        KeyPair keyPair = generateKeyPair();
        RSAPublicKey publicKey = (RSAPublicKey) keyPair.getPublic();
        RSAPrivateKey privateKey = (RSAPrivateKey) keyPair.getPrivate();

        RSAKey build = new RSAKey.Builder(publicKey)
                .privateKey(privateKey)
                .keyID(UUID.randomUUID().toString())
                .build();

        return new ImmutableJWKSet<>(new JWKSet(build));
    }

    private static KeyPair generateKeyPair() {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(2048);
            return keyPairGenerator.generateKeyPair();
        } catch (Exception exception) {
            throw new RuntimeException("failed to generate keypair");
        }
    }

    @Bean
    public JwtDecoder jwtDecoder(JWKSource<SecurityContext> jwkSource) {
        return OAuth2AuthorizationServerConfiguration.jwtDecoder(jwkSource);
    }

//    @Bean
//    public AuthorizationServerSettings authorizationServerSettings() {
//        return AuthorizationServerSettings.builder()
//                .authorizationEndpoint("/oauth/authorize")
//                .build();
//    }


    // ✅ CORRECTED BEAN
    @Bean
    public AuthorizationServerSettings authorizationServerSettings() {
        return AuthorizationServerSettings.builder().build();
    }

    // =========================================================
    // TOKEN CUSTOMIZATION
    // =========================================================
    @Bean
    public OAuth2TokenCustomizer<JwtEncodingContext> jwtCustomizer() {
        return context -> {
            if (context.getTokenType().getValue().equals("access_token") ||
                    context.getTokenType().getValue().equals(OidcParameterNames.ID_TOKEN)) {

                Authentication principal = context.getPrincipal();
                String username = principal.getName();

                Optional.ofNullable(authService.getUserByUsername(username)).ifPresent(user -> {
                    JwtClaimsSet.Builder claims = context.getClaims();
                    claims.claim("roles", authService.getRoles(user));
                    claims.claim("features", authService.getFeatures(user));
                    claims.claim("sub", username);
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
    public OAuth2TokenGenerator<?> tokenGenerator(JWKSource<SecurityContext> jwkSource, OAuth2TokenCustomizer<JwtEncodingContext> jwtCustomizer) {
        JwtGenerator jwtGenerator = new JwtGenerator(new NimbusJwtEncoder(jwkSource));
        jwtGenerator.setJwtCustomizer(jwtCustomizer);

        OAuth2TokenGenerator<OAuth2RefreshToken> refreshTokenOAuth2TokenGenerator = new CustomOAuth2RefreshTokenGenerator();

        return new DelegatingOAuth2TokenGenerator(jwtGenerator, refreshTokenOAuth2TokenGenerator);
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

    // =========================================================
    // REFRESH TOKEN CUSTOM LOGIC
    // =========================================================
    public static final class CustomOAuth2RefreshTokenGenerator implements OAuth2TokenGenerator<OAuth2RefreshToken> {
        private final StringKeyGenerator refreshTokenGenerator = new Base64StringKeyGenerator(Base64.getUrlEncoder().withoutPadding(), 96);
        private final Clock clock = Clock.systemUTC();

        @Nullable
        public OAuth2RefreshToken generate(OAuth2TokenContext context) {
            if (!OAuth2TokenType.REFRESH_TOKEN.equals(context.getTokenType())) {
                return null;
            } else {
                Instant issuedAt = this.clock.instant();
                Instant expiresAt = issuedAt.plus(context.getRegisteredClient().getTokenSettings().getRefreshTokenTimeToLive());
                return new OAuth2RefreshToken(this.refreshTokenGenerator.generateKey(), issuedAt, expiresAt);
            }
        }
    }

    private static final class PublicClientRefreshTokenAuthentication extends OAuth2ClientAuthenticationToken {
        public PublicClientRefreshTokenAuthentication(String clientId) {
            super(clientId, ClientAuthenticationMethod.NONE, null, null);
        }
        public PublicClientRefreshTokenAuthentication(RegisteredClient registeredClient) {
            super(registeredClient, ClientAuthenticationMethod.NONE, null);
        }
    }

    private static final class PublicClientRefreshTokenAuthenticationConverter implements AuthenticationConverter {
        @Override
        public @org.jspecify.annotations.Nullable Authentication convert(HttpServletRequest request) {
            String grantType = request.getParameter(OAuth2ParameterNames.GRANT_TYPE);
            if (!AuthorizationGrantType.REFRESH_TOKEN.getValue().equals(grantType)) {
                return null;
            }
            String clientId = request.getParameter(OAuth2ParameterNames.CLIENT_ID);
            if (!StringUtils.hasText(clientId)) {
                return null;
            }
            return new PublicClientRefreshTokenAuthentication(clientId);
        }
    }

    private final class PublicClientRefreshProvider implements AuthenticationProvider {
        private final RegisteredClientRepository registeredClientRepository;

        public PublicClientRefreshProvider(RegisteredClientRepository registeredClientRepository) {
            this.registeredClientRepository = registeredClientRepository;
        }

        @Override
        public Authentication authenticate(@NonNull Authentication authentication) throws AuthenticationException {
            PublicClientRefreshTokenAuthentication auth = (PublicClientRefreshTokenAuthentication) authentication;

            if (!ClientAuthenticationMethod.NONE.equals(auth.getClientAuthenticationMethod())) {
                return null;
            }

            String clientId = Objects.requireNonNull(auth.getPrincipal()).toString();
            RegisteredClient registeredClient = registeredClientRepository.findByClientId(clientId);

            if (registeredClient == null) {
                throw new OAuth2AuthenticationException(new OAuth2Error(OAuth2ErrorCodes.INVALID_CLIENT, "client is not valid", null));
            }
            if (!registeredClient.getClientAuthenticationMethods().contains(auth.getClientAuthenticationMethod())) {
                throw new OAuth2AuthenticationException(new OAuth2Error(OAuth2ErrorCodes.INVALID_CLIENT, "authentication method is not registered with client", null));
            }
            return new PublicClientRefreshTokenAuthentication(registeredClient);
        }

        @Override
        public boolean supports(Class<?> authentication) {
            return PublicClientRefreshTokenAuthentication.class.isAssignableFrom(authentication);
        }
    }
//
//    @Bean
//    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
//        return config.getAuthenticationManager();
//    }


     @Bean
     public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
     }
}
