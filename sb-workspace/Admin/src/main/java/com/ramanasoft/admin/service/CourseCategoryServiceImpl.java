package com.ramanasoft.admin.service;

import com.ramanasoft.admin.dto.CourseCategoryDTO;
import com.ramanasoft.admin.entity.CourseCategory;
import com.ramanasoft.admin.repository.CourseCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseCategoryServiceImpl implements CourseCategoryService {

    private final CourseCategoryRepository repository;
    private final ModelMapper modelMapper;

    @Override
    public CourseCategoryDTO createCategory(CourseCategoryDTO dto) {
        CourseCategory category = modelMapper.map(dto, CourseCategory.class);
        return modelMapper.map(repository.save(category), CourseCategoryDTO.class);
    }

    @Override
    public List<CourseCategoryDTO> getAllCategories() {
        return repository.findAll()
                .stream()
                .map(cat -> modelMapper.map(cat, CourseCategoryDTO.class))
                .toList();
    }

    @Override
    public CourseCategoryDTO getCategoryById(Long id) {
        CourseCategory category = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
        return modelMapper.map(category, CourseCategoryDTO.class);
    }

    @Override
    public CourseCategoryDTO updateCategory(Long id, CourseCategoryDTO dto) {
        CourseCategory category = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));

        category.setName(dto.getName());
        category.setDescription(dto.getDescription());

        return modelMapper.map(repository.save(category), CourseCategoryDTO.class);
    }

    @Override
    public void deleteCategory(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Category not found with id: " + id);
        }
        repository.deleteById(id);
    }

    // 🔍 SEARCH IMPLEMENTATION
    @Override
    public List<CourseCategoryDTO> searchCategories(String name, String description) {
        return repository.searchCategories(name, description)
                .stream()
                .map(cat -> modelMapper.map(cat, CourseCategoryDTO.class))
                .toList();
    }
}
