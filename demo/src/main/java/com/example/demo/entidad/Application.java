package com.example.demo.entidad;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "application")
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "App_id")
    private Long App_id;

    @Column(name = "app_code", nullable = false, unique = true)
    private String code;

    @Column(name = "app_name", nullable = false)
    private String name;

    @Column(name = "app_description")
    private String description;
}
