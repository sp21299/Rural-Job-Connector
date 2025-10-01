package com.project.rural_job_connector.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.rural_job_connector.Entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);

}
