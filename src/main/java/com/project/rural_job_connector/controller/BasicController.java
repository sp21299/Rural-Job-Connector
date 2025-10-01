package com.project.rural_job_connector.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BasicController {

    @Autowired
    private 
    @GetMapping("/index")
    String index() {
        return "index";
    }
     @GetMapping("/about")
    public String about() {
        return "about";
    }
    @GetMapping("/jobs")
    public String jobs() {
        return "jobs";
    }
     @GetMapping("/contact")
    public String contact() {
        return "contact";
    }
    
    @GetMapping("/home")
    public String home() {
        return "/worker/home";
    }
    @GetMapping("/myJobs")
    public String myJobs() {
        return "/worker/myJobs";
    }
     @GetMapping("/notification")
    public String notification() {
        return "/worker/notification";
    }
    @GetMapping("/profile")
    public String profile() {
        return "/worker/profile";
    }
    @GetMapping("/register")
    public String register() {
        return "/register";
    }
    @GetMapping("/worker/home")
    public String dashboard() {
        return "/worker/home";
    }
    
}
