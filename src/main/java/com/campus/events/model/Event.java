package com.campus.events.model;

import jakarta.persistence.*;
import jdk.jfr.Enabled;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "event")
@Data
@NoArgsConstructor
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false, length = 100)
    private String title;

    @Column(name = "description", nullable = false, length = 100)
    private String description;

    @Column(name = "location", nullable = false, length = 100)
    private String location;

    @Column(name = "startDateTime", nullable = false)
    private LocalDateTime startDateTime;

    @Column(name = "endDateTime", nullable = false)
    private LocalDateTime endDateTime;

    @Column(name = "status", nullable = false)
    private EventStatus status;

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true,fetch = FetchType.LAZY)
    private List<Registration> registrations = new ArrayList<>();
}
/*


Participant (Participant)

id: Long (Clau primària)

name: String (Nom complet)

email: String (Adreça electrònica, única)

Relació: OneToMany amb Registration (un participant pot tenir moltes inscripcions).

Registration (Inscripció)

id: Long (Clau primària)

registrationDate: LocalDate (Data d'inscripció)

status: Enum (Valors possibles: REGISTERED, CANCELLED, ATTENDED)

Relació: ManyToOne amb Event.

Relació: ManyToOne amb Participant.

Un participant no pot tenir més d'una inscripció al mateix esdeveniment.*/
