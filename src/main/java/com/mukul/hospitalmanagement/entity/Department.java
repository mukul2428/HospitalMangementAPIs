package com.mukul.hospitalmanagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    // head doctor = one-to-one relationship, as only one doctor can be head of one department or vice versa
    // owning side(other side doesn't have knowledge) = as it can not present without doctor
    @OneToOne
    private Doctor headDoctor;

    // one department can have many doctors and one doctor can work in many departments
    // for many-to-many relationship = join table is created = this will be automatically created by hibernate
    // here, pair of doctor id and department id will be both primary key and foreign key
    @ManyToMany
    @JoinTable(
            name = "my_dpt_doctors",
            joinColumns = @JoinColumn(name = "dpt_id"),
            inverseJoinColumns = @JoinColumn(name = "doctor_id")
    )
    private Set<Doctor> doctors = new HashSet<>();

}
