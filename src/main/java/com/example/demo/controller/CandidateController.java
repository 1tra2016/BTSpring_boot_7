package com.example.demo.controller;

import com.example.demo.dto.request.CandidateCreateDTO;
import com.example.demo.dto.request.CandidateUpdateDTO;
import com.example.demo.dto.wrapper.ApiResponse;
import com.example.demo.dto.response.CandidateResponseDTO;
import com.example.demo.entity.Candidate;
import com.example.demo.service.CandidateService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    @Autowired
    private CandidateService candidateService;
    @Autowired
    private JsonMapper.Builder builder;

//    @PostMapping
//    public ResponseEntity<?> createCandidate(
//            @Valid @RequestBody CandidateCreateDTO request,
//            BindingResult result
//    ) {
//        if (result.hasErrors()) {
//            List<String> errors = result.getFieldErrors()
//                    .stream()
//                    .map(error -> error.getField() + ": " + error.getDefaultMessage())
//                    .toList();
//
//            return ResponseEntity.badRequest().body(errors);
//        }
//
//        return ResponseEntity.ok(candidateService.createCandidate(request));
//    }

    @PostMapping
    public ApiResponse<Candidate> create(
            @Valid @RequestBody CandidateCreateDTO request) {

        Candidate response = candidateService.createCandidate(request);

        return ApiResponse.<Candidate>builder()
                .status("SUCCESS")
                .message("Candidate created successfully")
                .data(response)
                .build();
    }

    @PutMapping("/update/{id}")
    public ApiResponse<CandidateResponseDTO> updateCandidate(
            @PathVariable Long id,
            @Valid @ModelAttribute CandidateUpdateDTO request) {

        CandidateResponseDTO response = candidateService.updateCandidate(id, request);

        return new ApiResponse<>(
                "SUCCESS",
                "Candidate updated successfully",
                response
        );
    }
}
