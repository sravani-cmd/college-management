package com.ramanasoft.college.service;

import com.ramanasoft.college.entity.CoursePanel;
import com.ramanasoft.college.entity.CollegePanel;
import com.ramanasoft.college.repository.CoursePanelRepository;
import com.ramanasoft.college.repository.CollegePanelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoursePanelServiceImpl implements CoursePanelService {

    @Autowired
    private CoursePanelRepository courseRepository;

    @Autowired
    private CollegePanelRepository collegeRepository;

    @Override
    public CoursePanel createCourse(Long collegeId, CoursePanel course) {

        // Fetch parent College
        CollegePanel college = collegeRepository.findById(collegeId)
                .orElseThrow(() -> new RuntimeException("College not found with id: " + collegeId));

        // Set relationship
        course.setCollegePanel(college);

        return courseRepository.save(course);
    }

    @Override
    public CoursePanel getCourseById(Long courseId) {
        return courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));
    }

    @Override
    public List<CoursePanel> getCoursesByCollegeId(Long collegeId) {
        return courseRepository.findByCollegePanelId(collegeId);
    }

    @Override
    public List<CoursePanel> getAllCourses() {
        return courseRepository.findAll();
    }

    @Override
    public CoursePanel updateCourse(Long courseId, CoursePanel updatedCourse) {

        CoursePanel existing = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));

        existing.setCourseName(updatedCourse.getCourseName());
        existing.setFees(updatedCourse.getFees());
        existing.setEligibility(updatedCourse.getEligibility());

        return courseRepository.save(existing);
    }

    @Override
    public void deleteCourse(Long courseId) {
        if (!courseRepository.existsById(courseId)) {
            throw new RuntimeException("Course not found with id: " + courseId);
        }
        courseRepository.deleteById(courseId);
    }
}
