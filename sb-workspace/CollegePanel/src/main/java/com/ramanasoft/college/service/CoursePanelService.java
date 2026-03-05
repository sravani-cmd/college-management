package com.ramanasoft.college.service;

import com.ramanasoft.college.entity.CoursePanel;
import java.util.List;

public interface CoursePanelService {

    CoursePanel createCourse(Long collegeId, CoursePanel course);

    CoursePanel getCourseById(Long courseId);

    List<CoursePanel> getCoursesByCollegeId(Long collegeId);

    List<CoursePanel> getAllCourses();

    CoursePanel updateCourse(Long courseId, CoursePanel course);

    void deleteCourse(Long courseId);
}
