package com.example.triage.controller;

import com.example.triage.dto.TriageRequest;
import com.example.triage.dto.TriageResponse;
import com.example.triage.service.TriageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class TriageController {

    @Autowired
    private TriageService triageService;

    @PostMapping("/triage")
    public ResponseEntity<TriageResponse> handleTriage(@RequestBody TriageRequest request) {
        TriageResponse response = triageService.process(request);
        return ResponseEntity.ok(response);
    }
}