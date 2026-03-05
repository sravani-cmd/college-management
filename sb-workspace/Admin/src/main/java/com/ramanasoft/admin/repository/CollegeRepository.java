package com.ramanasoft.admin.repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ramanasoft.admin.entity.College;

@Repository
public interface CollegeRepository extends JpaRepository<College, Long> {

    // Find colleges by city
    List<College> findByCity(String city);

    // Find colleges by state
    List<College> findByState(String state);

    // Find college by name
    College findByName(String name);

    // Check if college exists by name
    boolean existsByName(String name);
    @Query("SELECT c FROM College c WHERE " +
            "(:name IS NULL OR LOWER(c.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
            "(:description IS NULL OR LOWER(c.description) LIKE LOWER(CONCAT('%', :description, '%'))) AND " +
            "(:city IS NULL OR LOWER(c.city) LIKE LOWER(CONCAT('%', :city, '%'))) AND " +
            "(:state IS NULL OR LOWER(c.state) LIKE LOWER(CONCAT('%', :state, '%'))) AND " +
            "(:imageUrl IS NULL OR LOWER(c.imageUrl) LIKE LOWER(CONCAT('%', :imageUrl, '%'))) AND " +
            "(:ranking IS NULL OR LOWER(c.ranking) LIKE LOWER(CONCAT('%', :ranking, '%'))) AND " +
            "(:accreditation IS NULL OR LOWER(c.accreditation) LIKE LOWER(CONCAT('%', :accreditation, '%'))) AND " +
            "(:highestPackage IS NULL OR c.highestPackage = :highestPackage) AND " +
            "(:fees IS NULL OR c.fees = :fees) AND " +
            "(:websiteUrl IS NULL OR LOWER(c.websiteUrl) LIKE LOWER(CONCAT('%', :websiteUrl, '%')))")
     List<College> searchColleges(
         @Param("name") String name,
         @Param("description") String description,
         @Param("city") String city,
         @Param("state") String state,
         @Param("imageUrl") String imageUrl,
         @Param("ranking") String ranking,
         @Param("accreditation") String accreditation,
         @Param("highestPackage") Double highestPackage,
         @Param("fees") Double fees,
         @Param("websiteUrl") String websiteUrl
     );
 }


