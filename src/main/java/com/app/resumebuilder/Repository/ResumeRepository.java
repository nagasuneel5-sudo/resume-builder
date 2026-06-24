package com.app.resumebuilder.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.resumebuilder.model.Resume;

public interface ResumeRepository extends JpaRepository<Resume, Long> {

    List<Resume> findByUserId(Long userId);
}
