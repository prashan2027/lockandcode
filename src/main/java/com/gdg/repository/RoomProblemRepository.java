package com.gdg.repository;

import com.gdg.entity.Room;
import com.gdg.entity.RoomProblem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface RoomProblemRepository extends JpaRepository<RoomProblem, UUID> {

    boolean existsByRoomIdAndProblemId(UUID roomId, UUID problemId);

    List<RoomProblem> findByRoom(Room room);

}
