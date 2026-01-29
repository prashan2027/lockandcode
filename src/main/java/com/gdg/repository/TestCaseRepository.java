package com.gdg.repository;

import com.gdg.entity.TestCase;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TestCaseRepository extends JpaRepository<TestCase, UUID> {

    public List<TestCase>  findByProblemId(UUID problemId);
}
