package com.example.demo.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entidad.Version_company;

public interface VersionCompanyRepository extends JpaRepository<Version_company, Long> {
   
    
}
