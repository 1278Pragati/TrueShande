package com.trueshade.controller;

import com.trueshade.dto.request.BrandRequestDto;
import com.trueshade.dto.response.BrandResponseDto;
import com.trueshade.service.BrandService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/brands")
@RequiredArgsConstructor
public class BrandController {

    private final BrandService brandService;

    // POST http://localhost:8080/api/brands
    @PostMapping
    public ResponseEntity<BrandResponseDto> createBrand(@Valid @RequestBody BrandRequestDto requestDto) {
        BrandResponseDto responseDto = brandService.createBrand(requestDto);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    // GET http://localhost:8080/api/brands/{id}
    @GetMapping("/{id}")
    public ResponseEntity<BrandResponseDto> getBrandById(@PathVariable Long id) {
        BrandResponseDto responseDto = brandService.getBrandById(id);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping
    public ResponseEntity<List<BrandResponseDto>> getAllBrands(
            @RequestParam(required = false) String query
    ) {
        List<BrandResponseDto> brands = brandService.getAllBrands(query);
        return ResponseEntity.ok(brands);
    }
}
