package com.mukul.hospitalmanagement.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime appointmentTime;

    @Column(length = 500)
    private String reason;

    // we decide owning side by checking which entity can remain without any dependency
    // the one who cant remain without dependency will be owning side
    // for keeping single source of truth, we have owning side and inverse side
    // Updates to the mapped field on the Inverse side cannot update the foreign key.

    @ManyToOne // can have multiple appointment for a single patient
    // so, many appointment to one patient
//    @ToString.Exclude
    // owning side - a foreign key(patient table doesn't know about this)
    @JoinColumn(name = "patient_id", nullable = false) // patient is required and not nullable
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
//    @ToString.Exclude
    // owning side - a foreign key (doctor table doesn't know about this)
    @JoinColumn(nullable = false)
    private Doctor doctor;
}
