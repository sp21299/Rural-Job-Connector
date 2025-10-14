package com.project.rural_job_connector.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.rural_job_connector.Entity.Job;
import com.project.rural_job_connector.Entity.User;

public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByUser(User user); // remove Optional<User>


    
}
