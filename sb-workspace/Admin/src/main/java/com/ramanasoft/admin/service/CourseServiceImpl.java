package com.ramanasoft.admin.service;

import com.ramanasoft.admin.dto.CourseDTO;
import com.ramanasoft.admin.entity.Course;
import com.ramanasoft.admin.repository.CollegeRepository;
import com.ramanasoft.admin.repository.CourseCategoryRepository;
import com.ramanasoft.admin.repository.CourseRepository;
import com.ramanasoft.admin.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final CollegeRepository collegeRepository;
    private final CourseCategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    @Override
    public CourseDTO createCourse(CourseDTO dto) {
        Course course = modelMapper.map(dto, Course.class);
        course.setCollege(
                collegeRepository.findById(dto.getCollegeId())
                        .orElseThrow(() -> new RuntimeException("College not found"))
        );
        course.setCategory(
                categoryRepository.findById(dto.getCategoryId())
                        .orElseThrow(() -> new RuntimeException("Category not found"))
        );
        return modelMapper.map(courseRepository.save(course), CourseDTO.class);
    }

    @Override
    public List<CourseDTO> getAllCourses() {
        return courseRepository.findAll()
                .stream()
                .map(course -> modelMapper.map(course, CourseDTO.class))
                .toList();
    }

    @Override
    public CourseDTO getCourseById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        return modelMapper.map(course, CourseDTO.class);
    }

    @Override
    public List<CourseDTO> getCoursesByCollege(Long collegeId) {
        return courseRepository.findByCollegeId(collegeId)
                .stream()
                .map(course -> modelMapper.map(course, CourseDTO.class))
                .toList();
    }

    @Override
    public List<CourseDTO> getCoursesByCategory(Long categoryId) {
        return courseRepository.findByCategoryId(categoryId)
                .stream()
                .map(course -> modelMapper.map(course, CourseDTO.class))
                .toList();
    }

    @Override
    public CourseDTO updateCourse(Long id, CourseDTO dto) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        course.setName(dto.getName());
        course.setDuration(dto.getDuration());
        course.setFees(dto.getFees());
        course.setEligibility(dto.getEligibility());
        course.setCollege(
                collegeRepository.findById(dto.getCollegeId()).orElseThrow()
        );
        course.setCategory(
                categoryRepository.findById(dto.getCategoryId()).orElseThrow()
        );

        return modelMapper.map(courseRepository.save(course), CourseDTO.class);
    }

    @Override
    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new RuntimeException("Course not found");
        }
        courseRepository.deleteById(id);
    }
    @Override
    public List<CourseDTO> searchCourses(
            String name,
            Long collegeId,
            Long categoryId,
            Double fees,
            String duration) {

        return courseRepository.searchCourses(
                        name,
                        collegeId,
                        categoryId,
                        fees,
                        duration
                )
                .stream()
                .map(course -> modelMapper.map(course, CourseDTO.class))
                .toList();
    }

}
