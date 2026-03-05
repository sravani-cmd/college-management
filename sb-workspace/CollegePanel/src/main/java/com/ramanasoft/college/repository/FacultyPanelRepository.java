package com.ramanasoft.college.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ramanasoft.college.entity.FacultyPanel;



	public interface FacultyPanelRepository extends JpaRepository<FacultyPanel, Long> {

	    List<FacultyPanel> findByCollegePanelCollegeId(Long collegeId);
	}


