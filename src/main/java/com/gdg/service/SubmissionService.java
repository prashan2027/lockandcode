package com.gdg.service;

import com.gdg.dto.SubmitCodeRequest;
import com.gdg.entity.Problem;
import com.gdg.entity.Room;
import com.gdg.entity.Submission;
import com.gdg.entity.User;
import com.gdg.repository.ProblemRepository;
import com.gdg.repository.RoomRepository;
import com.gdg.repository.SubmissionRepository;
import com.gdg.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SubmissionService {

    private final SubmissionRepository submissionRepository;
    private final RoomRepository roomRepository;
    private  final ProblemRepository problemRepository;
    private final UserRepository userRepository;

    public Submission submit(SubmitCodeRequest submissionreq) {

        Optional<Room> room = roomRepository.findById(submissionreq.roomId);
        Optional<Problem> problem=problemRepository.findById(submissionreq.problemId);
        Optional<User> user=userRepository.findById(submissionreq.userId);

           Submission submission =new Submission();
           submission.setCode(submissionreq.code);
           submission.setLanguage(submissionreq.language);
           submission.setRoom(room.get());
           submission.setUser(user.get());
           submission.setProblem(problem.get());
           submission.setResult("PENDING");
        return submissionRepository.save(submission);
    }

}

