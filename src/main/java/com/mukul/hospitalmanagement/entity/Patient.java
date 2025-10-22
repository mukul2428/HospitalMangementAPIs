package com.mukul.hospitalmanagement.entity;

import com.mukul.hospitalmanagement.entity.type.BloodGroupType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity // for creating table and schema
@ToString // to convert object data to toString
@Getter
@Setter
// @table = it changes configuration of table like name
@Table(
        name = "patient",
        // for uniqueness, adding unique email and (name & birthDate)
        uniqueConstraints = {
//                @UniqueConstraint(name = "unique_patient_email", columnNames = {"email"}),
                @UniqueConstraint(name = "unique_patient_name_birthdate", columnNames = {"name", "birthDate"})
        },
        // if creates index based on birthDate for retrieving data faster(for making query faster)
        // hibernate also automatically creates indexes for unique constraints
        indexes = {
                @Index(name = "idx_patient_birth_date", columnList = "birthDate")
        }
)
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // existing name column will not be removed from DB if already have it, new patient_name will be created
//    @Column(name = "patient_name", nullable = false, length = 40) // for changing configs of column
//    private String name;

    @Column(nullable = false, length = 40)
    private String name;

//    @ToString.Exclude // it will exclude from toString function
    private LocalDate birthDate;

    @Column(unique = true, nullable = false) // so instead of having UniqueConstraint we can use this
    private String email;

    private String gender;

    // for handling timestamps
    @CreationTimestamp
    @Column(updatable = false) // no-one should be able to update it
    private LocalDateTime createdAt;

    // its of type BloodGroupType which is an enum(accepts only given blood groups)
    @Enumerated(EnumType.STRING) // for storing string in db else it will use ordinal(numbers)
    // this is also a kind of constraints(or check)
    private BloodGroupType bloodGroup;

    // having association with insurance entity(this is foreign key) = owning side
    @JoinColumn(name = "patient_insurance_id") // changing join column name
    @OneToOne // one to one association(means 1 insurance for 1 patient or 1 patient for 1 insurance)
    private Insurance insurance; // this will automatically add insurance_id column in table of patient(this column is called join column)

    // one patient can have multiple appointments - so, used List<Appointment>
    // this is inverse side
    @OneToMany(mappedBy = "patient", cascade = {CascadeType.REMOVE}, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<Appointment> appointments = new ArrayList<>();
}
