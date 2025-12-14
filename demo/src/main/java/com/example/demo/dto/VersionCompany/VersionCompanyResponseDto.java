package com.example.demo.dto.VersionCompany;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VersionCompanyResponseDto {

    private Long version_company_id;
    private String version_company_description;

    private Long company_id;
    private String company_name; // para mostrar el nombre

    private Long version_id;
    private String version;
    private String version_description;
}
