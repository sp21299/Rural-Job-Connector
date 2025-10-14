package com.project.rural_job_connector.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.project.rural_job_connector.dto.JobDto;
import com.project.rural_job_connector.service.JobService;

import jakarta.servlet.http.HttpSession;


@Controller
public class JobController {

    @Autowired
    private JobService jobService;

     @PostMapping("/employer/save-job")
    public String saveJob(@ModelAttribute JobDto jobDto, HttpSession session) {
        String email = (String) session.getAttribute("email");
        if(email == null) {
            return "redirect:/login"; // prevent null email
        }
        jobService.saveJob(jobDto, email);
        return "redirect:/employer/postedJobs";
    }
    @GetMapping("/employer/jobs")
    @ResponseBody
    public List<JobDto> getJobs(HttpSession session) {
        String role = (String) session.getAttribute("role");
        Long userId = (Long) session.getAttribute("userId");

        if (!"employer".equals(role) || userId == null) {
            return List.of();
        }

        return jobService.getJobsByUserId(userId); // updated method
    }



    
}
