package com.klef.fsad.exam.client;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.klef.fsad.exam.entity.Project;
import com.klef.fsad.exam.service.ProjectService;

import java.util.Date;

@Component
public class ClientDemo implements CommandLineRunner {

    private final ProjectService service;

    public ClientDemo(ProjectService service) {
        this.service = service;
    }

    @Override
    public void run(String... args) throws Exception {
        Project p = new Project("Demo Project", "Test Desc", new Date(), "ACTIVE");
        service.saveProject(p);

        System.out.println("Inserted ID: " + p.getId());

        Project fetched = service.getProjectById(p.getId());
        System.out.println("Fetched: " + fetched.getName());
    }
}