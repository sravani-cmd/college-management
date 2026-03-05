package com.ramanasoft.admin.service;

import com.ramanasoft.admin.dto.CourseCategoryDTO;
import java.util.List;

public interface CourseCategoryService {

    CourseCategoryDTO createCategory(CourseCategoryDTO dto);

    List<CourseCategoryDTO> getAllCategories();

    CourseCategoryDTO getCategoryById(Long id);

    CourseCategoryDTO updateCategory(Long id, CourseCategoryDTO dto);

    void deleteCategory(Long id);

    // 🔍 SEARCH
    List<CourseCategoryDTO> searchCategories(String name, String description);
}
