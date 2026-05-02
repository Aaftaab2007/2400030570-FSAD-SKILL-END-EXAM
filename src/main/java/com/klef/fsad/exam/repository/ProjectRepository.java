package com.klef.fsad.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.exam.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> 
{
}