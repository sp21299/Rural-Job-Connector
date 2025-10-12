package com.project.rural_job_connector.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;




@Controller
public class BasicController {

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
   
    @GetMapping("/myJobs")
    public String myJobs() {
        return "/worker/myJobs";
    }
     @GetMapping("/notification")
    public String notification() {
        return "/worker/notification";
    }
    @GetMapping("/test")
    public String test() {
        return "/worker/test";
    }
    
    @GetMapping("/register")
    public String register() {
        return "/register";
    }
    @GetMapping("/worker/home")
    public String dashboard() {
        return "/worker/home";
    }
    @GetMapping("/newJob")
    public String getMethodName() {
        return "/worker/newJob";
    }
    @GetMapping("/sample")
    public String sample() {
        return "/sample";
    }
    
}
