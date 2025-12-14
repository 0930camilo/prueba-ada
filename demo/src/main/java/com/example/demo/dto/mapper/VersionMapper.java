package com.example.demo.dto.mapper;

import com.example.demo.dto.Version.VersionRequestDto;
import com.example.demo.dto.Version.VersionResponseDto;
import com.example.demo.entidad.Application;
import com.example.demo.entidad.Version;

public class VersionMapper {

    public static VersionResponseDto toDto(Version v) {
        if (v == null) return null;
        return new VersionResponseDto(
                v.getVersion_id(),
                v.getVersion(),
                v.getVersion_description(),
                v.getApplication().getApp_id()
        );
    }

    public static Version toEntity(VersionRequestDto dto, Application app) {
        Version v = new Version();
        v.setVersion(dto.getVersion());
        v.setVersion_description(dto.getVersion_description());
        v.setApplication(app);
        return v;
    }

    // 🔹 Método para actualizar parcialmente sin borrar valores anteriores
    public static void updateEntityFromDto(VersionRequestDto dto, Version entity, Application app) {
        if (dto.getVersion() != null) {
            entity.setVersion(dto.getVersion());
        }
        if (dto.getVersion_description() != null) {
            entity.setVersion_description(dto.getVersion_description());
        }
        if (app != null) {
            entity.setApplication(app);
        }
    }
}
