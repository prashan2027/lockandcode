package com.gdg.service;

import com.gdg.entity.TestCase;
import com.gdg.repository.RoomProblemRepository;
import com.gdg.repository.TestCaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TestService {

    private final TestCaseRepository testCaseRepository;

    public TestCase addTestCase(TestCase testCase) {
        return testCaseRepository.save(testCase);
    }

    public List<TestCase> getByProblem(UUID problemId) {
        return testCaseRepository.findByProblemId(problemId);
    }



}
