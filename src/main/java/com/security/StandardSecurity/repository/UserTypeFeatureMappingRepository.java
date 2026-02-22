package com.security.StandardSecurity.repository;

import com.security.StandardSecurity.entity.UserTypeFeatureMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserTypeFeatureMappingRepository extends JpaRepository<UserTypeFeatureMapping, Integer> {
    @Query(value = "SELECT feature_id FROM db_schema.user_type_feature_mapping WHERE user_type_id = :userTypeId", nativeQuery = true)
    List<Integer> findFeatureIdsByUserTypeId(Integer userTypeId);
}
