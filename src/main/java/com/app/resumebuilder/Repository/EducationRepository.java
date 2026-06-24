package com.app.resumebuilder.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.resumebuilder.model.Education;

public interface EducationRepository extends JpaRepository<Education, Long> {

    List<Education> findByResumeId(Long resumeId);
}
