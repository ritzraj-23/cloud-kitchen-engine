package com.cloudkitchen.engine.controller;
import com.cloudkitchen.engine.dto.request.BrandRequest;
import com.cloudkitchen.engine.dto.response.BrandResponse;
import com.cloudkitchen.engine.model.Brand;
import com.cloudkitchen.engine.service.BrandService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v1/brands")
public class BrandController {
    private final BrandService brandService;
    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }
    @PreAuthorize("hasRole('BRAND_MANAGER')")
    @PostMapping
    public ResponseEntity<BrandResponse> create(@RequestBody BrandRequest request) {

        Brand brand = new Brand();
        brand.setName(request.name());

        Brand saved = brandService.create(brand);

        BrandResponse response = new BrandResponse(
                saved.getId(),
                saved.getName()
        );

        return ResponseEntity.ok(response);
    }
    @GetMapping
    public List<BrandResponse> getAll() {
        return brandService.getAll();
    }
}