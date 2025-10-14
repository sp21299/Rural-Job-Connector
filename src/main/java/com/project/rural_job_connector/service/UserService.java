package com.project.rural_job_connector.service;

import java.util.Optional;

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


    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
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
    public User findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    // public void updateUser(User updatedUser, String email) {
    //     User existingUser = userRepository.findByEmail(email);
    //     if (existingUser != null) {
    //         // Update fields
    //         existingUser.setName(updatedUser.getName());
    //         existingUser.setLocation(updatedUser.getLocation());
    //         existingUser.setSkills(updatedUser.getSkills());
    //         existingUser.setExperience(updatedUser.getExperience());
    //         // Save updated user
    //         userRepository.save(existingUser);
    //     }
    // }

//     public UserDto getUserByEmail(String email) {
//     User user = userRepository.findByEmail(email);
//     if (user != null) {
//         UserDto dto = new UserDto();
//         dto.setName(user.getName());
//         dto.setEmail(user.getEmail());
//         return dto;
//     }
//     return null;
// }

   public void saveUser(User user) {
    userRepository.save(user);
   }


   public Optional<User> findById(Long userId) {

        return userRepository.findById(userId);
   }
}

