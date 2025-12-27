package com.examly.springapp.service;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.GrievanceCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GrievanceCategoryServiceImpl implements GrievanceCategoryService {

    @Autowired
    private GrievanceCategoryRepository grievanceCategoryRepository;

    @Override
    public GrievanceCategory addGrievanceCategory(GrievanceCategory category) {
        return grievanceCategoryRepository.save(category);
    }

    @Override
    public List<GrievanceCategory> getAllGrievanceCategories() {
        return grievanceCategoryRepository.findAll();
    }

    @Override
    public GrievanceCategory getGrievanceCategoryById(Long id) {
        return grievanceCategoryRepository.findById(id).orElse(null);
    }

    @Override
    public List<GrievanceCategory> searchCategoriesByName(String name) {
        return grievanceCategoryRepository.findByCategoryNameContainingIgnoreCase(name);
    }

    @Override
    public GrievanceCategory updateGrievanceCategory(Long id, GrievanceCategory category) {
        return grievanceCategoryRepository.findById(id).map(existing -> {
            existing.setCategoryName(category.getCategoryName());
            existing.setDescription(category.getDescription());
            existing.setDepartment(category.getDepartment());
            return grievanceCategoryRepository.save(existing);
        }).orElse(null);
    }
}