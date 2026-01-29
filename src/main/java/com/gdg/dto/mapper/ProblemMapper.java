package com.gdg.dto.mapper;

import com.gdg.dto.CreateProblemRequest;
import com.gdg.entity.Problem;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class ProblemMapper {

    public Problem toProblem(CreateProblemRequest req) {

        if(req == null) return null;

        Problem problem=new Problem();
        problem.setTitle(req.title);
        problem.setDescription(req.description);
        problem.setDifficulty(req.difficulty);
        problem.setTopic(req.topic);
        problem.setSampleInput(req.sampleInput);
        problem.setSampleOutput(req.sampleOutput);

        return problem;
    }
}
