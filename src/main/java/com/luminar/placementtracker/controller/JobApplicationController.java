package com.luminar.placementtracker.controller;

import com.luminar.placementtracker.dto.application.ApplicationRequest;
import com.luminar.placementtracker.dto.application.ApplicationResponse;
import com.luminar.placementtracker.entity.ApplicationStatus;
import com.luminar.placementtracker.service.JobApplicationService;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;

    public JobApplicationController(JobApplicationService jobApplicationService) {
        this.jobApplicationService = jobApplicationService;
    }

    @PostMapping
    public ResponseEntity<ApplicationResponse> create(@Valid @RequestBody ApplicationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(jobApplicationService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<ApplicationResponse>> listMine(
            @RequestParam(required = false) ApplicationStatus status
    ) {
        return ResponseEntity.ok(jobApplicationService.listMine(status));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApplicationResponse> getMine(@PathVariable Long id) {
        return ResponseEntity.ok(jobApplicationService.getMine(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApplicationResponse> updateMine(@PathVariable Long id,
                                                          @Valid @RequestBody ApplicationRequest request) {
        return ResponseEntity.ok(jobApplicationService.updateMine(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMine(@PathVariable Long id) {
        jobApplicationService.deleteMine(id);
        return ResponseEntity.noContent().build();
    }
}
