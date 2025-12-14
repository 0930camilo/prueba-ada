package com.example.demo.dto.Company;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CompanyResponseDto {
    
  private Long id_company ;
    private String codigo_company ;
    private String name_company;
    private String description_company ;
}
