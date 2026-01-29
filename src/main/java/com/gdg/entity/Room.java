package com.gdg.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "rooms")
public class Room {

    @Id
    @GeneratedValue
    private UUID id;

    private String name;
    private String roomCode;   // code shared with participants
    private String status;     // UPCOMING / LIVE / ENDED

}
