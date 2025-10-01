package com.project.rural_job_connector.mapstruct;

import org.mapstruct.Mapper;

import com.project.rural_job_connector.Entity.User;
import com.project.rural_job_connector.dto.UserDto;

@Mapper(componentModel = "spring")
public interface UserMapper {

   User toEntity(UserDto userDto);
    UserDto toDto(User user); 
} 
