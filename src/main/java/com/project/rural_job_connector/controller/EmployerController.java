package com.project.rural_job_connector.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.project.rural_job_connector.dto.JobDto;
import com.project.rural_job_connector.service.JobService;

import jakarta.servlet.http.HttpSession;


@Controller
public class EmployerController {

    @Autowired
    private JobService jobService;
    
    @GetMapping("/employer/home")
    public String getMethodName(HttpSession session) {
        String role = (String) session.getAttribute("role");
    if (!"employer".equals(role)) {
        return "redirect:/login";
    }
    return "/employer/home";
    }
    @GetMapping("/employer/postedJobs")
public String postedJobs(HttpSession session, Model model) {
    String role = (String) session.getAttribute("role");
    if (!"employer".equals(role)) {
        return "redirect:/login";
    }

    // Suppose you have a JobService to fetch employer's jobs
    List<JobDto> jobs = jobService.getJobsByUserId((Long) session.getAttribute("userId"));
    model.addAttribute("jobs", jobs);

    return "employer/postedJobs";
}

    @GetMapping("/employer/addJob")
    public String addjob() {
        return "employer/addJob";
    }
    @GetMapping("/employer/applicants")
    public String applicants() {
        return "/employer/applicants";
    }
    
}
