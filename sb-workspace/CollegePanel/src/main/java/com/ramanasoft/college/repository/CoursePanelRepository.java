package com.ramanasoft.college.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ramanasoft.college.entity.CoursePanel;

	public interface CoursePanelRepository extends JpaRepository<CoursePanel, Long> {

	    List<CoursePanel> findByCollegePanelId(Long collegeId);
	}


