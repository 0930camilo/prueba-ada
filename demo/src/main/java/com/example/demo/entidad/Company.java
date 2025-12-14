package com.example.demo.entidad;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "company")
public class Company {
    

    @Id
     
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_company ;
    private String codigo_company ;
    private String name_company;
    private String description_company ;
}
