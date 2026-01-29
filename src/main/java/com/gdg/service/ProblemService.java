package com.gdg.service;

import com.gdg.dto.CreateProblemRequest;
import com.gdg.dto.ProblemAdminResponse;
import com.gdg.dto.TestCaseRequest;
import com.gdg.dto.mapper.ProblemMapper;
import com.gdg.entity.Problem;
import com.gdg.entity.TestCase;
import com.gdg.repository.ProblemRepository;
import com.gdg.repository.TestCaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProblemService {

    private final ProblemRepository problemRepository;
    private final ProblemMapper problemMapper;
    private final TestCaseRepository testCaseRepository;

    public Problem addProblem(CreateProblemRequest req) {

      Problem problem=problemMapper.toProblem(req);
      problemRepository.save(problem);

      for (TestCaseRequest request : req.testcases){
          TestCase testCase=new TestCase();
          testCase.setInput(request.input);
          testCase.setExpectedOutput(request.expectedOutput);
          testCase.setProblem(problem);
          testCaseRepository.save(testCase);
      }
      return problem;
    }

    public List<Problem> getAllProblems() {
        return problemRepository.findAll();
    }

    public Problem getProblem(UUID id) {
        return problemRepository.findById(id).orElseThrow();
    }

    public ProblemAdminResponse getProblemwithTestcase(UUID id) {

        Problem problem=problemRepository.findById(id).orElseThrow();
        List<TestCase> testCase=testCaseRepository.findByProblemId(id);
        ProblemAdminResponse response=new ProblemAdminResponse();
        response.id=problem.getId();
        response.title=problem.getTitle();
        response.description=problem.getDescription();
        response.difficulty=problem.getDifficulty();
        response.topic=problem.getTopic();
        response.testCases=testCase;
        return response;
    }

}
