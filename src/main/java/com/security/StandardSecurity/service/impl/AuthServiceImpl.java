package com.security.StandardSecurity.service.impl;

import com.security.StandardSecurity.dto.AuthRequest;
import com.security.StandardSecurity.dto.AuthResponse;
import com.security.StandardSecurity.entity.Feature;
import com.security.StandardSecurity.entity.User;
import com.security.StandardSecurity.entity.UserType;
//import com.security.StandardSecurity.jwt.JwtConfig;
import com.security.StandardSecurity.repository.FeatureRepository;
import com.security.StandardSecurity.repository.UserRepository;
import com.security.StandardSecurity.repository.UserTypeRepository;
import com.security.StandardSecurity.service.AuthService;
import com.security.StandardSecurity.util.Constant;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final FeatureRepository featureRepository;
    private final UserTypeRepository userTypeRepository;
//    private  AuthenticationManager authenticationManager;
//    private final JwtConfig jwtConfig;

    @Override
    public User getUserByUsername(String username) {
        return userRepository
                .findByUsernameAndIsActiveTrue(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Username not found"));
    }

//    @Override
//    public List<String> getFeatures(User user) {
//        return Optional.ofNullable(user)
//                .map(User::getRoleId)
//                .map(featureRepository::getAllFeatureByRoleId)
//                .map(featureList->featureList
//                        .stream().map(Feature::getName).collect(Collectors.toList()))
//                .orElseThrow(() -> new UsernameNotFoundException("Username not found"));
//    }
//
//
//    @Override
//    public List<String> getRoles(User user) {
//        return Optional.ofNullable(user)
//                .map(User::getUserTypeId)
//                .flatMap(userTypeRepository::findById)
//                .map(UserType::getName)
//                .map(List::of)
//                .orElseThrow(() -> new UsernameNotFoundException("Username not found"));
//    }
//
//
//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities(User user) {
//        return Optional.ofNullable(user)
//                .map(User::getRoleId)
//                .map(featureRepository::getAllFeatureByRoleId)
//                .map(featureList->
//                        featureList.stream().map(feature ->
//                                        new SimpleGrantedAuthority(Constant.FEATURE_PREFIX + feature.getName()))
//                        .collect(Collectors.toList()))
//                .orElseThrow(() -> new UsernameNotFoundException("Username not found"));
//    }



    @Override
    public List<String> getRoles(User user) {
        if (user == null || user.getUserTypeId() == null) {
            return List.of();
        }
        return userTypeRepository.findById(user.getUserTypeId())
                .map(UserType::getName)
                .map(List::of)
                .orElse(List.of()); // Safely return an empty list if not found in DB
    }

    @Override
    public List<String> getFeatures(User user) {
        if (user == null || user.getRoleId() == null) {
            return List.of();
        }
        List<Feature> features = featureRepository.getAllFeatureByRoleId(user.getRoleId());
        return features.stream()
                .map(Feature::getName)
                .collect(Collectors.toList());
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities(User user) {
        if (user == null || user.getRoleId() == null) {
            return List.of();
        }
        List<Feature> features = featureRepository.getAllFeatureByRoleId(user.getRoleId());
        return features.stream()
                .map(feature -> new SimpleGrantedAuthority(Constant.FEATURE_PREFIX + feature.getName()))
                .collect(Collectors.toList());
    }


//    @Override
//    public AuthResponse authenticate(AuthRequest request) {
//
//        if(request == null) {
//            throw new NoSuchElementException("request is null");
//        }
//
//        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(
//                request.getUsername(), request.getPassword());
//
//        System.out.println(request.getUsername()+" "+request.getPassword());
//
//        Authentication authentication=authenticationManager.authenticate(usernamePasswordAuthenticationToken);
//
//         User user= userRepository.findByUsernameAndIsActiveTrue(request.getUsername())
//                 .orElseThrow(() -> new UsernameNotFoundException("Username not found"));
//
//        System.out.println(user.getEmail()+" "+user.getPassword()+" "+user.getUsername()+"abcdef");
//
//
//        String jwtToken = jwtConfig.generateToken(user, getFeatures(user), getRoles(user));
//
//        System.out.println(jwtToken+"jwtToken122222");
//
//        return AuthResponse.builder()
//                .message("token")
//                .token(jwtToken).build();
//
//
//    }

}



