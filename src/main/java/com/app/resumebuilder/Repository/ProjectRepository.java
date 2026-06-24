package com.app.resumebuilder.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.resumebuilder.model.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByResumeId(Long resumeId);
}
