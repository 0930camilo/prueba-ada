package com.example.demo.dto.Aplication;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApplicationResponseDto {
    private Long App_id;
    private String app_code;
    private String app_name;
    private String app_description;
}
