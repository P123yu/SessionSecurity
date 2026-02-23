//package com.security.StandardSecurity.controller;
//
//import com.security.StandardSecurity.dto.AuthRequest;
//import com.security.StandardSecurity.dto.AuthResponse;
//import com.security.StandardSecurity.entity.User;
//import com.security.StandardSecurity.service.AuthService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/auth")
//@RequiredArgsConstructor
//public class AuthController {
//
//    private final AuthService authService;
//
//    @PostMapping("/login")
//    public ResponseEntity<AuthResponse> authenticate(@RequestBody AuthRequest request) {
//        System.out.println("called");
//               AuthResponse authResponse=authService.authenticate(request);
//               return ResponseEntity.ok(authResponse);
//           }
//}
//
