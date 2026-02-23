//package com.security.StandardSecurity.config;
//
//import com.nimbusds.jose.JWSHeader;
//import com.nimbusds.jose.JWSObject;
//import com.nimbusds.jose.jwk.JWK;
//import com.nimbusds.jose.jwk.JWKSet;
//import com.nimbusds.jose.jwk.RSAKey;
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//import java.net.URL;
//import java.security.interfaces.RSAPublicKey;
//import java.util.List;
//
//@Component
//
//public class OAuth2JwtVerifier {
//
//    @Value("${oauth2.public-key-url}")
//    private String publicKeyUrl;
//
//    // Cache the JWKSet so we don't make a network request on every API call
//    private JWKSet cachedJwkSet;
//    private long lastFetchTime = 0;
//    private static final long CACHE_DURATION_MS = 3600000; // 1 hour
//
//    public Claims verifyOAuth2Token(String rawToken) throws Exception {
//        // Fetch or used cached Public Keys
//        if (cachedJwkSet == null || System.currentTimeMillis() - lastFetchTime > CACHE_DURATION_MS) {
//            cachedJwkSet = JWKSet.load(new URL(publicKeyUrl));
//            lastFetchTime = System.currentTimeMillis();
//        }
//
//        JWSObject jwsObject = JWSObject.parse(rawToken);
//        JWSHeader header = jwsObject.getHeader();
//        String kid = header.getKeyID();
//
//        JWK jwk = cachedJwkSet.getKeyByKeyId(kid);
//        if (jwk == null) {
//            throw new Exception("Unknown key id: " + kid);
//        }
//
//        RSAPublicKey publicKey = ((RSAKey) jwk).toRSAPublicKey();
//
//        // Verify using JJWT and the extracted RSA Public Key
//        return Jwts.parser()
//                .verifyWith(publicKey)
//                .build()
//                .parseSignedClaims(rawToken)
//                .getPayload();
//    }
//}