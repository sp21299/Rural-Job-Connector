package com.project.rural_job_connector.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.project.rural_job_connector.Entity.User;
import com.project.rural_job_connector.dto.UserDto;
import com.project.rural_job_connector.mapstruct.UserMapper;
import com.project.rural_job_connector.repository.UserRepository;


@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMapper userMapper;

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();


    public void registerUser(UserDto userDto) {
        // encode password
        userDto.setPassword(passwordEncoder.encode(userDto.getPassword()));
        User user = userMapper.toEntity(userDto);
        userRepository.save(user);
    }


   public boolean loginUser(UserDto userDto) {
    User user = userRepository.findByEmail(userDto.getEmail());
    if (user != null && passwordEncoder.matches(userDto.getPassword(), user.getPassword())) {
        return true; // login successful
    }
    else
    {
       return false; // login failed
    }
}

}
