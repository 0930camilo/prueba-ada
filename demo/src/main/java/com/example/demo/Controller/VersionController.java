package com.example.demo.Controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.dto.Version.VersionRequestDto;
import com.example.demo.dto.Version.VersionResponseDto;
import com.example.demo.service.VersionService;
import com.example.demo.util.ApiResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/version")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class VersionController {

    private final VersionService versionService;

    @PostMapping("/crear-version")
    public ResponseEntity<ApiResponse<VersionResponseDto>> crear(@RequestBody VersionRequestDto dto) {
        System.out.println("📌 Recibida petición: " + dto);

        VersionResponseDto created = versionService.crearVersion(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse<>(true, HttpStatus.CREATED.value(),
                        "Versión creada correctamente", created)
        );
    }
   

    
 
 @GetMapping("/list-versions")
public ResponseEntity<ApiResponse<List<VersionResponseDto>>> listar() {
    List<VersionResponseDto> versions = versionService.listarVersions();

    String mensaje = versions.isEmpty()
            ? "No hay versiones registradas"
            : "Todas las versiones listadas";

    return ResponseEntity.ok(
            new ApiResponse<>(true, HttpStatus.OK.value(), mensaje, versions)
    );
}



    @PutMapping("/update-version/{id}")
    public ResponseEntity<ApiResponse<VersionResponseDto>> actualizar(  
            @PathVariable Long id,
            @RequestBody VersionRequestDto dto) {
        VersionResponseDto actualizado = versionService.actualizarVersion(id, dto);
        return ResponseEntity.ok(
                new ApiResponse<>(true, HttpStatus.OK.value(),
                        "Versión actualizada correctamente", actualizado)
        );
    }
}
