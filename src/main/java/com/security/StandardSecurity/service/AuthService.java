package com.security.StandardSecurity.service;

import com.security.StandardSecurity.dto.AuthRequest;
import com.security.StandardSecurity.dto.AuthResponse;
import com.security.StandardSecurity.entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
public interface AuthService {

    User getUserByUsername(String username);
    List<String> getFeatures(User user);
    List<String> getRoles(User user);
    Collection<? extends GrantedAuthority> getAuthorities(User user);
//    AuthResponse authenticate(AuthRequest request);


}
