package com.project.rural_job_connector.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.rural_job_connector.Entity.Job;
import com.project.rural_job_connector.repository.JobRepository;

@Service
public class JobService {
    @Autowired
    private JobRepository jobRepository;

    // Method to save a job
    public Job saveJob(Job job) {
        return jobRepository.save(job);
    }

    // Method to get all jobs
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }
}
