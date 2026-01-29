package com.gdg.controller;

import com.gdg.dto.CreateProblemRequest;
import com.gdg.dto.ProblemAdminResponse;
import com.gdg.entity.Problem;
import com.gdg.service.ProblemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/problems")
public class ProblemController {

    private final ProblemService problemService;

    public ProblemController(ProblemService problemService) {
        this.problemService = problemService;
    }

    @PostMapping("/add")
    public ResponseEntity<Problem> add(@RequestBody CreateProblemRequest problem) {
        return ResponseEntity.ok(problemService.addProblem(problem));
    }

    @GetMapping("/get")
    public ResponseEntity<List<Problem>> getAll() {

        return ResponseEntity.ok(problemService.getAllProblems());
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Problem> getById(@PathVariable UUID id) {

        try{
         return ResponseEntity.ok(problemService.getProblem(id));
        } catch (Exception e) {
         return ResponseEntity.notFound().build();
        }

        }

//        get problem with Testcases
    @GetMapping("/getproblem/{id}/admin")
    public ResponseEntity<ProblemAdminResponse> getProblemwithTestcase(@PathVariable UUID id) {
        return ResponseEntity.ok(problemService.getProblemwithTestcase(id));
    }



}

