package com.project.rural_job_connector.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.rural_job_connector.Entity.Job;
import com.project.rural_job_connector.Entity.User;
import com.project.rural_job_connector.dto.JobDto;
import com.project.rural_job_connector.mapstruct.JobMapper;
import com.project.rural_job_connector.repository.JobRepository;

@Service
public class JobService {
    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private UserService userService;
    @Autowired
    private JobMapper jobMapper;

    // Method to save a job
       public JobDto saveJob(JobDto jobDto, String email) {
        User user = userService.findByEmail(email);
        if(user == null) {
            throw new RuntimeException("Logged-in user not found");
        }

        Job job = jobMapper.toEntity(jobDto);
        job.setUser(user); // set managed User entity
        Job savedJob = jobRepository.save(job);

        return jobMapper.toDto(savedJob);
    }

    // Method to get all jobs
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

   public List<JobDto> getJobsByUserId(Long userId) {
    Optional<User> optionalUser = userService.findById(userId); 
    if (optionalUser.isEmpty()) {
        return List.of();
    }
    User user = optionalUser.get();
    List<Job> jobs = jobRepository.findByUser(user);
    return jobs.stream()
               .map(jobMapper::toDto)
               .toList();
}



    // public List<JobDto> getJobsByEmployer(String email) {
    //     User employer = userService.findByEmail(email);
    //     List<Job> jobs = (List<Job>) ;
    //     return (List<JobDto>) jobMapper.toDto(jobs);
    // }
}
