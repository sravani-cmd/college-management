package com.ramanasoft.admin.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.ramanasoft.admin.dto.CourseCategoryDTO;
import com.ramanasoft.admin.service.CourseCategoryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/categories")
@RequiredArgsConstructor
public class AdminCourseCategoryController {

    private final CourseCategoryService categoryService;

    @PostMapping
    public CourseCategoryDTO createCategory(@Valid @RequestBody CourseCategoryDTO dto) {
        return categoryService.createCategory(dto);
    }

    @GetMapping
    public List<CourseCategoryDTO> getAllCategories() {
        return categoryService.getAllCategories();
    }

    @GetMapping("/{id}")
    public CourseCategoryDTO getCategoryById(@PathVariable Long id) {
        return categoryService.getCategoryById(id);
    }

    @PutMapping("/{id}")
    public CourseCategoryDTO updateCategory(
            @PathVariable Long id,
            @Valid @RequestBody CourseCategoryDTO dto) {
        return categoryService.updateCategory(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return "Course Category deleted successfully with id : " + id;
    }

    // 🔍 SEARCH API 
    @GetMapping("/search")
    public List<CourseCategoryDTO> searchCategories(
            @RequestParam(name = "name", required = false) String name,
            @RequestParam(name = "description", required = false) String description) {

        return categoryService.searchCategories(
                (name != null && name.isEmpty()) ? null : name,
                (description != null && description.isEmpty()) ? null : description
        );
    }
}
