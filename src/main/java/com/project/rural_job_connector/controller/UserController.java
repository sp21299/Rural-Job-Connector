package com.project.rural_job_connector.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.PostMapping;

import com.project.rural_job_connector.Entity.User;
import com.project.rural_job_connector.dto.UserDto;
import com.project.rural_job_connector.service.UserService;



@Controller
public class UserController {

    @Autowired
    private UserService userService;

    // @GetMapping("/dashboard")
    // public String userDashboard(HttpSession session) {
    //     if(session.getAttribute("email") == null) {
    //         return "redirect:/login";
    //     }
    //     return "redirect:/worker/home";
    // }
    
    @GetMapping("/register")
    public String register() {
        return "/register";
    }
    @PostMapping("/register")
    public String registerUser(@ModelAttribute UserDto userDto) {
        
        userService.registerUser(userDto);
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
   @PostMapping("/login")
    public String userLogin(@ModelAttribute UserDto userDto, HttpSession session, Model model) {
    boolean success = userService.loginUser(userDto);
    if(success) {
          User fullUser = userService.getUserByEmail(userDto.getEmail());

        // Store useful info in session
        session.setAttribute("email", fullUser.getEmail());
        session.setAttribute("username", fullUser.getName()); // <-- here is your username
        session.setAttribute("role", fullUser.getRole());
        session.setAttribute("userId", fullUser.getId());

        if("employer".equals(fullUser.getRole())) {
            return "redirect:/employer/home"; // redirect to employer dashboard
        }
        else
        {
            return "redirect:/worker/home"; // redirect to worker dashboard
        }
    } else {
        model.addAttribute("error", "Invalid email or password");
        return "login"; // reload login page with error
    }
}  
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
    
}
