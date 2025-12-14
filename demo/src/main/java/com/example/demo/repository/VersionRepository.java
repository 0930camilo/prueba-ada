package com.example.demo.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entidad.Version;;

public interface VersionRepository extends JpaRepository<Version, Long> {
   
    
}
