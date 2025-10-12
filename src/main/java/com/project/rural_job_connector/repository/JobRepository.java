package com.project.rural_job_connector.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.rural_job_connector.Entity.Job;

public interface JobRepository extends JpaRepository<Job, Long> {

}
