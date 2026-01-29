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
@Table(name = "submissions")
public class Submission {

    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne
    private Room room;

    @ManyToOne
    private Problem problem;

    @ManyToOne
    private User user;

    private String language;   // Java / Python

    @Column(columnDefinition = "TEXT")
    private String code;

    private String result;     // ACCEPTED / WRONG
}
