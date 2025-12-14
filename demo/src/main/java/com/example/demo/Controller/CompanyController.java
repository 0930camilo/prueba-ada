package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.Company.CompanyRequestDto;
import com.example.demo.dto.Company.CompanyResponseDto;
import com.example.demo.service.CompanyService;
import com.example.demo.util.ApiResponse;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/company")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CompanyController {

    private final CompanyService companyService;

    @PostMapping("/crear-company")
    public ResponseEntity<ApiResponse<CompanyResponseDto>> crear(@RequestBody CompanyRequestDto dto) {
        CompanyResponseDto created = companyService.crearCompany(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(
                new ApiResponse<>(true, HttpStatus.CREATED.value(),
                        "Company creada correctamente", created)
        );
    }

    
 @GetMapping("/list-Companys")
    public ResponseEntity<ApiResponse<List<CompanyResponseDto>>> listar() {
        List<CompanyResponseDto> companies = companyService.listarCompanies();
        return ResponseEntity.ok(
                new ApiResponse<>(true, HttpStatus.OK.value(),
                        "Todas las companies listadas", companies)
        );
    }

    @PutMapping("/update-company/{id}")
    public ResponseEntity<ApiResponse<CompanyResponseDto>> actualizar(
            @PathVariable Long id,
            @RequestBody CompanyRequestDto dto) {
        CompanyResponseDto actualizado = companyService.actualizarCompany(id, dto);
        return ResponseEntity.ok(
                new ApiResponse<>(true, HttpStatus.OK.value(),
                        "Company actualizada correctamente", actualizado)
        );
    }

    @DeleteMapping("/delete-company/{id}")
    public ResponseEntity<ApiResponse<Void>> eliminar(@PathVariable Long id) {  
        companyService.eliminarCompany(id);
        return ResponseEntity.ok(
                new ApiResponse<>(true, HttpStatus.OK.value(),
                        "Company eliminada correctamente", null)
        );
    }
    @GetMapping("/get-company/{id}")
    public ResponseEntity<ApiResponse<CompanyResponseDto>> obtenerPorId(@PathVariable Long id) {
        CompanyResponseDto company = companyService.obtenerCompanyPorId(id);
        return ResponseEntity.ok(
                new ApiResponse<>(true, HttpStatus.OK.value(),
                        "Company obtenida correctamente", company)
        );
    }

    
}
