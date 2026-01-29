package com.gdg.dto;

import com.gdg.entity.TestCase;

import java.util.List;
import java.util.UUID;

public class ProblemAdminResponse {
    public UUID id;
    public String title;
    public String description;
    public String difficulty;
    public String topic;
    public List<TestCase> testCases;
}
