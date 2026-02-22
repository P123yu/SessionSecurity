package com.security.StandardSecurity.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Entity
@Table(name="user_type_feature_mapping")
public class UserTypeFeatureMapping {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer id;
    private Integer userTypeId;
    private Integer featureId;
}

