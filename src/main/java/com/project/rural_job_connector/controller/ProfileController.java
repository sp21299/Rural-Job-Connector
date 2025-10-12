package com.project.rural_job_connector.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.project.rural_job_connector.Entity.User;
import com.project.rural_job_connector.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class ProfileController {
    @Autowired
    private UserService userService;

    @GetMapping("/worker/profile")
    public String showProfilePage(Model model , HttpSession session) {
        if(session.getAttribute("email") == null) {
            return "redirect:/login";
        }
        String email = (String) session.getAttribute("email");
        User user = userService.getUserByEmail(email);
        model.addAttribute("user", user);

        // This returns a static page from templates/worker/profile.html
        return "/worker/profile";
    }
    
    @GetMapping("/editProfile")
    public String getMethodName() {
        return "/editProfile";
    }
 
}
