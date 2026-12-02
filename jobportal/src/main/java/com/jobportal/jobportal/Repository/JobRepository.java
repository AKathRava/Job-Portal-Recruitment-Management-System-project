package com.jobportal.jobportal.Repository;

import com.jobportal.jobportal.entities.Job;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JobRepository extends JpaRepository<Job, Long>
{

    Optional<Job> findJobById(Long id);
}
