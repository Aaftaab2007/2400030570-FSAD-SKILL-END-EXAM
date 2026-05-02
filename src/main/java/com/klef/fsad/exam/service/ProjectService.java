package com.klef.fsad.exam.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.entity.Project;
import com.klef.fsad.exam.repository.ProjectRepository;

@Service
public class ProjectService 
{
    @Autowired
    private ProjectRepository repo;

    public Project saveProject(Project project) {
        return repo.save(project);
    }

    public Project getProjectById(Long id) {
        Optional<Project> optional = repo.findById(id);
        return optional.orElse(null);
    }

	public Project getProject(Long id) {
		return null;
	}

	public Project addProject(Project existing) {
		return null;
	}
	public void deleteProject(Long id) {
	    repo.deleteById(id);
	}
}