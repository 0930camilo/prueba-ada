package com.example.demo.dto.Aplication;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationRequestDto {
    private String app_code;
    private String app_name;
    private String app_description;
}