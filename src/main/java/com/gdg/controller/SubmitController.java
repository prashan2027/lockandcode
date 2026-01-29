package com.gdg.controller;


import com.gdg.dto.SubmitCodeRequest;
import com.gdg.service.SubmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

@Service
@RequiredArgsConstructor
public class SubmitController {

    private final SubmissionService submissionService;

    @PostMapping
    public ResponseEntity<?> submit(SubmitCodeRequest submitCodeRequest){

     return ResponseEntity.ok(submissionService.submit(submitCodeRequest));
    }
}
