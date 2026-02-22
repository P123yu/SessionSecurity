package com.security.StandardSecurity.repository;

import com.security.StandardSecurity.entity.Feature;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeatureRepository extends JpaRepository<Feature, Integer> {
    @Query(value = """
			SELECT FE.*
			FROM db_schema.features AS FE
			INNER JOIN db_schema.role_feature_mapping AS RFM ON FE.id = RFM.feature_id
			WHERE RFM.role_id = :roleId
			""", nativeQuery = true)
    List<Feature> getAllFeatureByRoleId(@Param("roleId") Integer roleId);
}
