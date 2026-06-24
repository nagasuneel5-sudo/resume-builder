package com.app.resumebuilder.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.resumebuilder.model.Experience;

public interface ExperienceRepository extends JpaRepository<Experience, Long> {

    List<Experience> findByResumeId(Long resumeId);
}
