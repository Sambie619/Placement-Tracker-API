package com.luminar.placementtracker.controller;

import com.luminar.placementtracker.dto.company.CompanyRequest;
import com.luminar.placementtracker.dto.company.CompanyResponse;
import com.luminar.placementtracker.service.CompanyService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {

    private final CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @PostMapping
    public ResponseEntity<CompanyResponse> create(@Valid @RequestBody CompanyRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(companyService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<CompanyResponse>> listMine() {
        return ResponseEntity.ok(companyService.listMine());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompanyResponse> getMine(@PathVariable Long id) {
        return ResponseEntity.ok(companyService.getMine(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompanyResponse> updateMine(@PathVariable Long id,
                                                      @Valid @RequestBody CompanyRequest request) {
        return ResponseEntity.ok(companyService.updateMine(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMine(@PathVariable Long id) {
        companyService.deleteMine(id);
        return ResponseEntity.noContent().build();
    }
}
