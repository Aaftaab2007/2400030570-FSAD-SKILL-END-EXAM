package com.klef.fsad.exam.entity;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "projects")
public class Project 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;

    @SuppressWarnings("deprecation")
	@Temporal(TemporalType.DATE)
    private Date date;

    private String status;

    public Project() {}

    public Project(String name, String description, Date date, String status) {
        this.name = name;
        this.description = description;
        this.date = date;
        this.status = status;
    }

    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}