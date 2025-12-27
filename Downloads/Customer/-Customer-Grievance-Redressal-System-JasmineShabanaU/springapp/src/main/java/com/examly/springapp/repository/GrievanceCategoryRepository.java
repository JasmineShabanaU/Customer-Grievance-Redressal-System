package com.examly.springapp.repository;

import com.examly.springapp.model.GrievanceCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GrievanceCategoryRepository extends JpaRepository<GrievanceCategory, Long> {
    // This naming convention allows Spring Data JPA to generate the query automatically
    List<GrievanceCategory> findByCategoryNameContainingIgnoreCase(String name);
}