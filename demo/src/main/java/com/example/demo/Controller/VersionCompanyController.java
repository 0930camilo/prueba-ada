package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.VersionCompany.VersionCompanyRequestDto;
import com.example.demo.dto.VersionCompany.VersionCompanyResponseDto;
import com.example.demo.service.VersionCompanyService;
import com.example.demo.util.ApiResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/version-company")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class VersionCompanyController {

    private final VersionCompanyService versionCompanyService;

    @PostMapping("/crear")
    public ResponseEntity<ApiResponse<VersionCompanyResponseDto>> crear(@RequestBody VersionCompanyRequestDto dto) {
        VersionCompanyResponseDto created = versionCompanyService.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true, HttpStatus.CREATED.value(), "Asociación creada correctamente", created));
    }

    @GetMapping("/listar")
    public ResponseEntity<ApiResponse<List<VersionCompanyResponseDto>>> listar() {
        List<VersionCompanyResponseDto> lista = versionCompanyService.listar();
        return ResponseEntity.ok(
                new ApiResponse<>(true, HttpStatus.OK.value(), "Listado exitoso", lista));
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<ApiResponse<VersionCompanyResponseDto>> actualizar(
            @PathVariable Long id, @RequestBody VersionCompanyRequestDto dto) {

        VersionCompanyResponseDto updated = versionCompanyService.actualizar(id, dto);

        return ResponseEntity.ok(
                new ApiResponse<>(true, HttpStatus.OK.value(), "Actualizado exitosamente", updated));
    }
}
