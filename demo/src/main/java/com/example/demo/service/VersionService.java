package com.example.demo.service;


import java.util.List;


import com.example.demo.dto.Version.VersionRequestDto;
import com.example.demo.dto.Version.VersionResponseDto;




public interface VersionService {


    VersionResponseDto crearVersion(VersionRequestDto dto);
    List<VersionResponseDto> listarVersions();
    VersionResponseDto actualizarVersion(Long id, VersionRequestDto dto);
}


