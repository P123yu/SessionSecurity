//package com.security.StandardSecurity.jwt;
//
//import com.security.StandardSecurity.entity.User;
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.io.Decoders;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.stereotype.Service;
//
//import javax.crypto.SecretKey;
//import java.util.Date;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.function.Function;
//
//@Service
//public class JwtConfig {
//
//    // IMPORTANT: In production, put this in application.properties!
//    // Must be at least 256 bits (32 characters)
//    @Value("${jwt.secret-key:404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970}")
//    private String secretKey;
//
//    public String extractUsername(String token) {
//        return extractClaim(token, Claims::getSubject);
//    }
//
//    public List<String> extractFeatures(String token) {
//        return extractClaim(token, claims -> claims.get("features", List.class));
//    }
//
////    public String generateToken(User user, List<String> features, List<String> roles) {
////        Map<String, Object> claims = new HashMap<>();
////        claims.put("features", features);
////        claims.put("roles", roles);
////
////        return Jwts.builder()
////                .claims(claims)
////                .subject(user.getUsername())
////                .issuedAt(new Date(System.currentTimeMillis()))
////                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24)) // 24 hours
////                .signWith(getSigningKey())
////                .compact();
////    }
//
//
//
//    public String generateToken(User user, List<String> features, List<String> roles) {
//        return Jwts.builder()
//                .claim("features", features)  // Set custom claims cleanly
//                .claim("roles", roles)
//                .subject(user.getUsername())
//                .issuedAt(new Date(System.currentTimeMillis()))
//                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24)) // 24 hours
//                .signWith(getSigningKey())
//                .compact();
//    }
//
//    public boolean isTokenValid(String token, UserDetails userDetails) {
//        final String username = extractUsername(token);
//        return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
//    }
//
//    private boolean isTokenExpired(String token) {
//        return extractClaim(token, Claims::getExpiration).before(new Date());
//    }
//
//    private <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
//        final Claims claims = extractAllClaims(token);
//        return claimsResolver.apply(claims);
//    }
//
//    private Claims extractAllClaims(String token) {
//        return Jwts.parser()
//                .verifyWith(getSigningKey())
//                .build()
//                .parseSignedClaims(token)
//                .getPayload();
//    }
//
//    private SecretKey getSigningKey() {
//        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
//        return Keys.hmacShaKeyFor(keyBytes);
//    }
//}