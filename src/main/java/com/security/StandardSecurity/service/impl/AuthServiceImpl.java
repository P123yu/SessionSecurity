package com.security.StandardSecurity.service.impl;

import com.security.StandardSecurity.entity.Feature;
import com.security.StandardSecurity.entity.User;
import com.security.StandardSecurity.entity.UserType;
import com.security.StandardSecurity.repository.FeatureRepository;
import com.security.StandardSecurity.repository.UserRepository;
import com.security.StandardSecurity.repository.UserTypeRepository;
import com.security.StandardSecurity.service.AuthService;
import com.security.StandardSecurity.util.Constant;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final FeatureRepository featureRepository;
    private final UserTypeRepository userTypeRepository;

    @Override
    public User getUserByUsername(String username) {
        return userRepository
                .findByUsernameAndIsActiveTrue(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("Username not found"));
    }

    @Override
    public List<String> getFeatures(User user) {
        return Optional.ofNullable(user)
                .map(User::getRoleId)
                .map(featureRepository::getAllFeatureByRoleId)
                .map(featureList->featureList
                        .stream().map(Feature::getName).collect(Collectors.toList()))
                .orElseThrow(() -> new UsernameNotFoundException("Username not found"));
    }


    @Override
    public List<String> getRole(User user) {
        return Optional.ofNullable(user)
                .map(User::getUserTypeId)
                .flatMap(userTypeRepository::findById)
                .map(UserType::getName)
                .map(List::of)
                .orElseThrow(() -> new UsernameNotFoundException("Username not found"));
    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities(User user) {
        return Optional.ofNullable(user)
                .map(User::getRoleId)
                .map(featureRepository::getAllFeatureByRoleId)
                .map(featureList->
                        featureList.stream().map(feature ->
                                        new SimpleGrantedAuthority(Constant.FEATURE_PREFIX + feature.getName()))
                        .collect(Collectors.toList()))
                .orElseThrow(() -> new UsernameNotFoundException("Username not found"));
    }

}





//    @Override
//    public List<String> getFeatures(User user) {
//        return Optional.ofNullable(user)
//                .map(userInfo->featureRepository.getAllFeatureByRoleId(userInfo.getRoleId())
//                        .stream().map(Feature::getName).collect(Collectors.toList()))
//                .orElseThrow(() -> new UsernameNotFoundException("Username not found"));
//    }




//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities(User user) {
//        return Optional.ofNullable(user)
//                .map(userInfo -> featureRepository.getAllFeatureByRoleId(userInfo.getRoleId())
//                        .stream().map(feature ->
//                                new SimpleGrantedAuthority(Constant.FEATURE_PREFIX + feature.getName()))
//                        .collect(Collectors.toList()))
//                .orElseGet(List::of);
//    }