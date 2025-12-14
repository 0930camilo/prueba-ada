package com.example.demo.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entidad.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {
   
    
}
