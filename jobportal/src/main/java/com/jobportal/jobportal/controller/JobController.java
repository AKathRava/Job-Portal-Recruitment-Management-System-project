package com.jobportal.jobportal.controller;

import com.jobportal.jobportal.Dto.JobResponseDto;
import com.jobportal.jobportal.Dto.JobUpdateDto;
import com.jobportal.jobportal.entities.Job;
import com.jobportal.jobportal.exception.JobNotFoundException;
import com.jobportal.jobportal.service.JobService;
import com.jobportal.jobportal.service.UserService;
//import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
public class JobController
{

    private JobService jobService;

    @Autowired
    public JobController(JobService jobService)
    {
        this.jobService = jobService;
    }

    @PostMapping
    @PreAuthorize("hasRole('RECRUITER')")
    public ResponseEntity<String> createJob(@RequestBody Job job, Authentication authentication)//Spring Security provides information about the currently authenticated user.
    {
        String recruiterEmail = authentication.getName();

        jobService.createJob(job,recruiterEmail);

        return ResponseEntity.status(HttpStatus.CREATED).body("Job created successfully");
    }

    @GetMapping
    public ResponseEntity<List<JobResponseDto>> getAllJobs(Authentication authentication)
    {
        List<JobResponseDto> allJobs = jobService.getAllJobs();

        return ResponseEntity.status(HttpStatus.OK).body(allJobs);
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobResponseDto> getJobById(@PathVariable Long id) throws JobNotFoundException {

        JobResponseDto jobById = jobService.getJobById(id);

        return ResponseEntity.status(HttpStatus.OK).body(jobById);
    }


    @PutMapping("/{id}")
    @PreAuthorize("hasRole('RECRUITER')")
    public ResponseEntity<JobResponseDto> updateJob(
            @PathVariable Long id,
            @RequestBody JobUpdateDto dto,
            Authentication authentication) throws JobNotFoundException {

        String recruiterEmail = authentication.getName();

        JobResponseDto updatedJob =
                jobService.updateJob(id, dto, recruiterEmail);

        return ResponseEntity.ok(updatedJob);
    }

}
