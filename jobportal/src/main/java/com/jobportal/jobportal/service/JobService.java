package com.jobportal.jobportal.service;

import com.jobportal.jobportal.Dto.JobResponseDto;
import com.jobportal.jobportal.Dto.JobUpdateDto;
import com.jobportal.jobportal.Repository.JobRepository;
import com.jobportal.jobportal.Repository.UserRepository;
import com.jobportal.jobportal.entities.Job;
import com.jobportal.jobportal.entities.User;
import com.jobportal.jobportal.exception.JobAccessDeniedException;
import com.jobportal.jobportal.exception.JobNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class JobService
{
    private final JobRepository jobRepository;
    private final UserRepository userRepository;


    @Autowired
    public JobService(JobRepository jobRepository,UserRepository userRepository) {
        this.jobRepository = jobRepository;
        this.userRepository = userRepository;
    }

    public Job createJob(Job job,String recruiterEmail)
    {
        User recruiter = userRepository.findByEmail(recruiterEmail).orElseThrow(()->
                new RuntimeException("Recruiter not found."));

        job.setRecruiter(recruiter);
        job.setCreatedAt(LocalDateTime.now());

        return jobRepository.save(job);
    }

    public List<JobResponseDto> getAllJobs()
    {
        return jobRepository.findAll()
                .stream()
                .map(job->new JobResponseDto(
                        job.getId(),
                        job.getTitle(),
                        job.getCompanyName(),
                        job.getDescription(),
                        job.getSkills(),
                        job.getLocation(),
                        job.getSalary(),
                        job.getJobType(),
                        job.getCreatedAt(),
                        job.getRecruiter().getName()
                )).collect(Collectors.toList());
    }

    public  JobResponseDto getJobById(Long id) throws JobNotFoundException {
        Job job = jobRepository.findJobById(id).orElseThrow(()->
                 new JobNotFoundException("Job Not Found"));

        return new JobResponseDto(
                job.getId(),
                job.getTitle(),
                job.getCompanyName(),
                job.getDescription(),
                job.getSkills(),
                job.getLocation(),
                job.getSalary(),
                job.getJobType(),
                job.getCreatedAt(),
                job.getRecruiter().getName()
        );
    }

    public JobResponseDto updateJob(
            Long id,
            JobUpdateDto dto,
            String recruiterEmail) throws JobNotFoundException {

        Job job = jobRepository.findById(id)
                .orElseThrow(() ->
                        new JobNotFoundException("Job not found with ID: " + id));

        // Check job ownership
        if (!job.getRecruiter().getEmail().equals(recruiterEmail)) {
            throw new JobAccessDeniedException(
                    "You cannot update another recruiter's job");
        }

        // Update editable fields
        job.setTitle(dto.getTitle());
        job.setCompanyName(dto.getCompanyName());
        job.setDescription(dto.getDescription());
        job.setSkills(dto.getSkills());
        job.setLocation(dto.getLocation());
        job.setSalary(dto.getSalary());
        job.setJobType(dto.getJobType());

        Job updatedJob = jobRepository.save(job);

        return new JobResponseDto(
                updatedJob.getId(),
                updatedJob.getTitle(),
                updatedJob.getCompanyName(),
                updatedJob.getDescription(),
                updatedJob.getSkills(),
                updatedJob.getLocation(),
                updatedJob.getSalary(),
                updatedJob.getJobType(),
                updatedJob.getCreatedAt(),
                updatedJob.getRecruiter().getName()
        );
    }
}
