package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.Aplication.ApplicationRequestDto;
import com.example.demo.dto.Aplication.ApplicationResponseDto;

public interface ApplicationService {
    ApplicationResponseDto crearApplication(ApplicationRequestDto dto);
     List<ApplicationResponseDto> listarApplications();
     
    ApplicationResponseDto actualizarApplication(Long id, ApplicationRequestDto dto);
}
