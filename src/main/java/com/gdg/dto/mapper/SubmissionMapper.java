package com.gdg.dto.mapper;

import com.gdg.dto.SubmitCodeRequest;
import com.gdg.entity.Submission;
import org.springframework.stereotype.Component;

@Component
public class SubmissionMapper {

    public Submission tosubmission(SubmitCodeRequest request){
        Submission submission = new Submission();
        return submission;
    }

}
