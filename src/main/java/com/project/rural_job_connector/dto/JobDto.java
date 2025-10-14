package com.project.rural_job_connector.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class JobDto {

    private Long id;
    private String title;
    private String description;
    private String status;
    private String location;
    private String date;
    private String salary;
    private Long userId;
}
