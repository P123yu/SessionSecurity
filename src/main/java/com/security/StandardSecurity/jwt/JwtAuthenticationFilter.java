////package com.security.StandardSecurity.jwt;
////
////
////import jakarta.servlet.FilterChain;
////import jakarta.servlet.ServletException;
////import jakarta.servlet.http.HttpServletRequest;
////import jakarta.servlet.http.HttpServletResponse;
////import lombok.RequiredArgsConstructor;
////import org.springframework.context.annotation.Lazy;
////import org.springframework.lang.NonNull;
////import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
////import org.springframework.security.core.authority.SimpleGrantedAuthority;
////import org.springframework.security.core.context.SecurityContextHolder;
////import org.springframework.security.core.userdetails.UserDetails;
////import org.springframework.security.core.userdetails.UserDetailsService;
////import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
////import org.springframework.stereotype.Component;
////import org.springframework.web.filter.OncePerRequestFilter;
////
////import java.io.IOException;
////import java.util.List;
////import java.util.stream.Collectors;
////
////@Component
//////@RequiredArgsConstructor
////public class JwtAuthenticationFilter extends OncePerRequestFilter {
////
////    private final JwtConfig jwtConfig;
////    private final UserDetailsService userDetailsService;
////
////    public JwtAuthenticationFilter(JwtConfig jwtConfig, @Lazy UserDetailsService userDetailsService) {
////        this.jwtConfig = jwtConfig;
////        this.userDetailsService = userDetailsService;
////    }
////
////    @Override
////    protected void doFilterInternal(
////            @NonNull HttpServletRequest request,
////            @NonNull HttpServletResponse response,
////            @NonNull FilterChain filterChain
////    ) throws ServletException, IOException {
////
////        final String authHeader = request.getHeader("Authorization");
////        final String jwt;
////        final String username;
////
////        // 1. Check if the JWT exists
////        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
////            filterChain.doFilter(request, response);
////            return;
////        }
////
////        jwt = authHeader.substring(7); // Remove "Bearer "
////        username = jwtConfig.extractUsername(jwt);
////
////        // 2. If valid and user is not already authenticated
////        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
////            UserDetails userDetails = this.userDetailsService.loadUserByUsername(username);
////
////            if (jwtConfig.isTokenValid(jwt, userDetails)) {
////
////                // Extract features/roles from token to create Spring Authorities
////                List<String> features = jwtConfig.extractFeatures(jwt);
////                List<SimpleGrantedAuthority> authorities = features.stream()
////                        .map(f -> new SimpleGrantedAuthority("FEATURE_" + f))
////                        .collect(Collectors.toList());
////
////                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
////                        userDetails,
////                        null,
////                        authorities
////                );
////
////                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
////                SecurityContextHolder.getContext().setAuthentication(authToken);
////            }
////        }
////        filterChain.doFilter(request, response);
////    }
////}
//
//
//
//package com.security.StandardSecurity.jwt;
//
//import com.security.StandardSecurity.config.OAuth2JwtVerifier;
//import io.jsonwebtoken.Claims;
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.context.annotation.Lazy;
//import org.springframework.lang.NonNull;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.authority.SimpleGrantedAuthority;
//import org.springframework.security.core.context.SecurityContextHolder;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//import java.util.Base64;
//import java.util.List;
//import java.util.stream.Collectors;
//
//@Component
//public class JwtAuthenticationFilter extends OncePerRequestFilter {
//
//    private final JwtConfig jwtConfig;
//    private final UserDetailsService userDetailsService;
//    private final OAuth2JwtVerifier oAuth2JwtVerifier;
//
//    // @Lazy breaks the circular dependency
//    public JwtAuthenticationFilter(JwtConfig jwtConfig,
//                                   @Lazy UserDetailsService userDetailsService,
//                                   OAuth2JwtVerifier oAuth2JwtVerifier) {
//        this.jwtConfig = jwtConfig;
//        this.userDetailsService = userDetailsService;
//        this.oAuth2JwtVerifier = oAuth2JwtVerifier;
//    }
//
//    @Override
//    protected void doFilterInternal(
//            @NonNull HttpServletRequest request,
//            @NonNull HttpServletResponse response,
//            @NonNull FilterChain filterChain
//    ) throws ServletException, IOException {
//
//        final String authHeader = request.getHeader("Authorization");
//
//        // 1. Check if the JWT exists
//        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//            filterChain.doFilter(request, response);
//            return;
//        }
//
//        final String jwt = authHeader.substring(7); // Remove "Bearer "
//
//        try {
//            // 2. Peek at the JWT Header to figure out who generated it
//            String headerJson = new String(Base64.getUrlDecoder().decode(jwt.split("\\.")[0]));
//
//            // If the header contains a Key ID ("kid") or uses RSA ("RS"), it's an OAuth2 token
//            boolean isOAuth2 = headerJson.contains("\"kid\"") || headerJson.contains("\"RS");
//
//            String username = null;
//            List<String> features = null;
//
//            // 3. Verify the token using the correct verifier
//            if (isOAuth2) {
//                Claims claims = oAuth2JwtVerifier.verifyOAuth2Token(jwt);
//                username = claims.getSubject();
//                features = claims.get("features", List.class);
//            } else {
//                username = jwtConfig.extractUsername(jwt);
//                features = jwtConfig.extractFeatures(jwt);
//            }
//
//            // 4. Authenticate the User
//            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
//                UserDetails userDetails = this.userDetailsService.loadUserByUsername(username);
//
//                // For OAuth2, if we got this far without an Exception, the signature is valid.
//                // We just make sure the user exists in our DB.
//                boolean isTokenValid = isOAuth2 ?
//                        username.equals(userDetails.getUsername()) :
//                        jwtConfig.isTokenValid(jwt, userDetails);
//
//                if (isTokenValid) {
//                    List<SimpleGrantedAuthority> authorities = features != null ?
//                            features.stream()
//                                    .map(f -> new SimpleGrantedAuthority("FEATURE_" + f))
//                                    .collect(Collectors.toList())
//                            : List.of();
//
//                    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
//                            userDetails,
//                            null,
//                            authorities
//                    );
//
//                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//                    SecurityContextHolder.getContext().setAuthentication(authToken);
//                }
//            }
//        } catch (Exception e) {
//            // Token is invalid, expired, or tampered with.
//            // We log it, and leave the Context empty so Spring Security rejects the request (403 Forbidden).
//            System.out.println("JWT Verification failed: " + e.getMessage());
//        }
//
//        filterChain.doFilter(request, response);
//    }
//}