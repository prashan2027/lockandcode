package com.gdg.service;

import com.gdg.dto.RoomProblemResponse;
import com.gdg.entity.*;
import com.gdg.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository roomRepository;
    private final RoomProblemRepository roomProblemRepository;
    private final UserRepository userRepository;
    private final RoomParticipantRepository roomParticipantRepository;
    private final ProblemRepository problemRepository;

    public Room createRoom(String name) {

        Room room = new Room();
        room.setName(name);
        room.setRoomCode(generateRoomCode());
        room.setStatus("CREATED");

        return roomRepository.save(room);
    }

    private String generateRoomCode() {
        return UUID.randomUUID().toString().substring(0, 5).toUpperCase();
    }

//    join room using code shared by gdg head or event manager
    public void joinRoom(String roomCode, UUID userId) {

        Room room = roomRepository
                .findByRoomCode(roomCode)
                .orElseThrow(() -> new RuntimeException("Invalid room code"));

        User user = userRepository
                .findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        RoomParticipant rp = new RoomParticipant();
        rp.setRoom(room);
        rp.setUser(user);

        roomParticipantRepository.save(rp);
    }

    public void assignProblems(UUID roomId, List<UUID> problemIds) {

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new IllegalArgumentException("Room not found"));

        for (UUID problemId : problemIds) {

            Problem problem = problemRepository.findById(problemId)
                    .orElseThrow(() -> new IllegalArgumentException("Problem not found"));

            boolean alreadyAssigned =
                    roomProblemRepository.existsByRoomIdAndProblemId(roomId, problemId);

            if (alreadyAssigned) {
                continue; // ignore duplicates
            }

            RoomProblem rp = new RoomProblem();
            rp.setRoom(room);
            rp.setProblem(problem);

            roomProblemRepository.save(rp);
        }

    }

    public List<RoomProblemResponse> getProblemsForRoom(UUID roomId) {

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new IllegalArgumentException("Room not found"));

        return roomProblemRepository.findByRoom(room)
                .stream()
                .map(rp -> {
                    Problem p = rp.getProblem();

                    RoomProblemResponse res = new RoomProblemResponse();
                    res.problemId = p.getId();
                    res.title = p.getTitle();
                    res.difficulty = p.getDifficulty();
                    res.topic = p.getTopic();

                    return res;
                })
                .toList();
    }

    public List<Room> getAllRooms(){
        return roomRepository.findAll();
    }


}
