package com.example.demo.dto.VersionCompany;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VersionCompanyRequestDto {

    private String version_company_description;

    private Long company_id; // 🔹 ID de la compañía relacionada
    private Long version_id; // 🔹 ID de la versión relacionada
}
