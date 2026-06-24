package com.app.resumebuilder.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.resumebuilder.model.Skill;

public interface SkillRepository extends JpaRepository<Skill, Long> {

    List<Skill> findByResumeId(Long resumeId);
}
