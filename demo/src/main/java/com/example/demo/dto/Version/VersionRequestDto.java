package com.example.demo.dto.Version;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VersionRequestDto {
    private String version;
    private String version_description;
    private Long application_id; // 🔹 Nuevo campo obligatorio
}
