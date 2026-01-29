package com.gdg.dto;

import java.util.List;


public class CreateProblemRequest {
    public String title;
    public String description;
    public String difficulty;
    public String topic;
    public String sampleInput;
    public String sampleOutput;

    public List<TestCaseRequest> testcases;
}
