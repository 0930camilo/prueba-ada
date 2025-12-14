package com.example.demo.entidad;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "version")
public class Version {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long version_id;

  

    private String version;
    private String version_description;


    @ManyToOne
    @JoinColumn(name = "App_id", nullable = false)
    private Application application;
}
