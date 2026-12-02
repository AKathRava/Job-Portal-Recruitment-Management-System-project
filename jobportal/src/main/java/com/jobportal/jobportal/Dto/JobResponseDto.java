package com.jobportal.jobportal.Dto;

import java.time.LocalDateTime;

//so that user will not see the recruiter password

public class JobResponseDto {

    private Long id;
    private String title;
    private String companyName;
    private String description;
    private String skills;
    private String location;
    private Double salary;
    private String jobType;
    private LocalDateTime createdAt;
    private String recruiterName;

    public JobResponseDto(Long id, String title, String companyName,
                          String description, String skills,
                          String location, Double salary,
                          String jobType, LocalDateTime createdAt,
                          String recruiterName) {

        this.id = id;
        this.title = title;
        this.companyName = companyName;
        this.description = description;
        this.skills = skills;
        this.location = location;
        this.salary = salary;
        this.jobType = jobType;
        this.createdAt = createdAt;
        this.recruiterName = recruiterName;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getCompanyName() { return companyName; }
    public String getDescription() { return description; }
    public String getSkills() { return skills; }
    public String getLocation() { return location; }
    public Double getSalary() { return salary; }
    public String getJobType() { return jobType; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public String getRecruiterName() { return recruiterName; }
}
