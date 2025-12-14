package com.example.demo.entidad;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "version_company")
public class Version_company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long version_company_id;

  

    private String version_company_description;


      @ManyToOne
    @JoinColumn(name = "company_id", nullable = false)
    private Company company;

    @ManyToOne
    @JoinColumn(name = "version_id", nullable = false)
    private Version version;
}
