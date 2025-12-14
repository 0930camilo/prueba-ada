package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import com.example.demo.service.ApplicationService;
import com.example.demo.dto.Aplication.ApplicationRequestDto;
import com.example.demo.dto.Aplication.ApplicationResponseDto;
import com.example.demo.util.ApiResponse;

@RestController
@RequestMapping("/application")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ApplicationController {

    private final ApplicationService applicationService;
@PostMapping("/crear-application")
public ResponseEntity<ApiResponse<ApplicationResponseDto>> crear(@RequestBody ApplicationRequestDto dto) {
    System.out.println("📌 Recibida petición: " + dto);
    ApplicationResponseDto created = applicationService.crearApplication(dto);
    return ResponseEntity.status(HttpStatus.CREATED).body(
            new ApiResponse<>(true, HttpStatus.CREATED.value(),
                    "Application creada correctamente", created)
    );
}

 @GetMapping("/list-applications")
    public ResponseEntity<ApiResponse<List<ApplicationResponseDto>>> listar() {
        List<ApplicationResponseDto> aplicaciones = applicationService.listarApplications();
        return ResponseEntity.ok(
                new ApiResponse<>(true, HttpStatus.OK.value(),
                        "Todas las aplicaciones listadas", aplicaciones)
        );
    }

    @PutMapping("/update-application/{id}")
    public ResponseEntity<ApiResponse<ApplicationResponseDto>> actualizar(
            @PathVariable Long id,
            @RequestBody ApplicationRequestDto dto) {
        ApplicationResponseDto actualizado = applicationService.actualizarApplication(id, dto);
        return ResponseEntity.ok(
                new ApiResponse<>(true, HttpStatus.OK.value(),
                        "Categoria actualizada correctamente", actualizado)
        );
    }
}
