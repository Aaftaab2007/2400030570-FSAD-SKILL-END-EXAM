package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.entity.Project;
import com.klef.fsad.exam.service.ProjectService;

@RestController
@RequestMapping("/project")
public class ProjectController 
{
    @Autowired
    private ProjectService service;

    @PostMapping("/add")
    public Project addProject(@RequestBody Project project) {
        return service.saveProject(project);
    }

    @GetMapping("/{id}")
    public Project getProject(@PathVariable Long id) {
        return service.getProjectById(id);
    }
    @PutMapping("/update/{id}")
    public Project updateProject(@PathVariable Long id, @RequestBody Project newProject) {
        Project existing = service.getProject(id);

        if (existing != null) {
            existing.setName(newProject.getName());
            existing.setDescription(newProject.getDescription());
            existing.setDate(newProject.getDate());
            existing.setStatus(newProject.getStatus());
            return service.addProject(existing);
        }

        return null;
    }
    @DeleteMapping("/delete/{id}")
    public String deleteProject(@PathVariable Long id) {
        service.deleteProject(id);
        return "Deleted Successfully";
    }
}