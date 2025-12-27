package com.examly.springapp.service;

import com.examly.springapp.model.GrievanceCategory;
import java.util.List;

public interface GrievanceCategoryService {
    // Standard CRUD
    GrievanceCategory addGrievanceCategory(GrievanceCategory category);
    List<GrievanceCategory> getAllGrievanceCategories();
    GrievanceCategory getGrievanceCategoryById(Long id);
    GrievanceCategory updateGrievanceCategory(Long id, GrievanceCategory category);
    
    // The search method that was causing the Controller error
    List<GrievanceCategory> searchCategoriesByName(String name);
}