package com.project.rural_job_connector.mapstruct;


import java.util.List;

import org.mapstruct.Mapper;

import com.project.rural_job_connector.Entity.Job;
import com.project.rural_job_connector.dto.JobDto;

import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface JobMapper {

    @Mapping(target = "user", ignore = true) // ignore user mapping
    Job toEntity(JobDto jobDto);

    JobDto toDto(Job job);

    List<JobDto> toDto(List<Job> jobs);
}
