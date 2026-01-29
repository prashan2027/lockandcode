package com.gdg.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "room_participants")
public class RoomParticipant {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    private Room room;

    @ManyToOne
    private User user;
}
