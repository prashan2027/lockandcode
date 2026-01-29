package com.gdg.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "room_problems")
public class RoomProblem {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    private Room room;

    @ManyToOne
    private Problem problem;

}
