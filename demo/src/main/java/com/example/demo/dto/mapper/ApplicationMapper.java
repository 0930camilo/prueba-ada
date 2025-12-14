package com.example.demo.dto.mapper;


import com.example.demo.dto.Aplication.ApplicationRequestDto;
import com.example.demo.dto.Aplication.ApplicationResponseDto;
import com.example.demo.entidad.Application;


public class ApplicationMapper {

    public static Application toEntity(ApplicationRequestDto dto) {
        Application a = new Application();
        a.setCode(dto.getApp_code());
        a.setName(dto.getApp_name());
        a.setDescription(dto.getApp_description());
        return a;
    }

    public static ApplicationResponseDto toDto(Application a) {
        return new ApplicationResponseDto(
                a.getApp_id(),
                a.getCode(),
                a.getName(),
                a.getDescription()
        );
    }

 public static void updateEntityFromDto(ApplicationRequestDto dto, Application entity) {
    if (dto.getApp_code() != null) {
        entity.setCode(dto.getApp_code());
    }
    if (dto.getApp_name() != null) {
        entity.setName(dto.getApp_name());
    }
    if (dto.getApp_description() != null) {
        entity.setDescription(dto.getApp_description());
    }
}


}
