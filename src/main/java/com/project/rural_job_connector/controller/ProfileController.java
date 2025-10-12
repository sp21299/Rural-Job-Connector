package com.project.rural_job_connector.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.project.rural_job_connector.Entity.User;
import com.project.rural_job_connector.dto.UserDto;
import com.project.rural_job_connector.service.UserService;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class ProfileController {
    @Autowired
    private UserService userService;

    @GetMapping("/worker/profile")
    public String showProfilePage(Model model , HttpSession session,UserDto userDto) {
        if(session.getAttribute("email") == null) {
            return "redirect:/login";
        }
        String email = (String) session.getAttribute("email");
        User user = userService.findByEmail(email);
        model.addAttribute("user", user);

        // This returns a static page from templates/worker/profile.html
        return "/worker/profile";
    }
    
  @GetMapping("/editProfile")
public String showEditProfile(Model model, HttpSession session) {
    String email = (String) session.getAttribute("email");
    if (email == null) {
        return "redirect:/login";
    }
    User user = userService.findByEmail(email);
    if (user == null) {
        return "redirect:/login";
    }
    model.addAttribute("user", user);
    return "/editProfile"; // no leading slash, Thymeleaf resolves templates/worker/editProfile.html
}

@PostMapping("/editProfile")
public String updateProfile(@ModelAttribute("user") User userForm, HttpSession session) {
    String email = (String) session.getAttribute("email");
    if (email == null) {
        return "redirect:/login";
    }

    User existingUser = userService.findByEmail(email);
    if (existingUser == null) {
        return "redirect:/login";
    }

    // Update allowed fields only
    existingUser.setName(userForm.getName());
    existingUser.setPhone(userForm.getPhone());
    existingUser.setSkills(userForm.getSkills());
    existingUser.setLocation(userForm.getLocation());
    existingUser.setExperience(userForm.getExperience());
    // do NOT overwrite email or password here

    userService.saveUser(existingUser); // saves updated entity
    return "redirect:/worker/profile";
}



    
}
