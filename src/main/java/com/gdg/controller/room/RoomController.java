package com.gdg.controller.room;

import com.gdg.dto.AssignProblemsRequest;
import com.gdg.dto.CreateRoomRequest;
import com.gdg.dto.JoinRoomRequest;
import com.gdg.dto.RoomProblemResponse;
import com.gdg.entity.Room;
import com.gdg.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/rooms")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;


    @PostMapping
    public ResponseEntity<?> createRoom(@RequestBody CreateRoomRequest request) {

        if (request.roomName == null || request.roomName.isBlank()) {
            return ResponseEntity
                    .badRequest()
                    .body("Room name cannot be empty");
        }

        Room room = roomService.createRoom(request.roomName);
        return ResponseEntity.status(HttpStatus.CREATED).body(room);
    }

//    join room by shared roomcode
    @PostMapping("/join")
    public ResponseEntity<?> joinRoom(@RequestBody JoinRoomRequest request) {

        try {
            roomService.joinRoom(request.roomCode, request.userId);
            return ResponseEntity.ok("Joined room successfully");

        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }
//assign the problems by admin
    @PostMapping("/assign-problems")
    public ResponseEntity<?> assignProblems(@RequestBody AssignProblemsRequest request) {

        try {
            roomService.assignProblems(request.roomId,request.problemIds);
            return ResponseEntity.ok("Problems assigned to room");

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

//    get the rooms problem
    @GetMapping("/{roomid}/problems")
    public ResponseEntity<List<RoomProblemResponse>> getAllProblems(@PathVariable UUID roomid) {
     return ResponseEntity.ok(roomService.getProblemsForRoom(roomid));
    }

//  get all the rooms by admin only allowed
    @GetMapping("/getrooms")
    public ResponseEntity<List<Room>> getAllRooms(){
    return ResponseEntity.ok(roomService.getAllRooms());
    }


}
