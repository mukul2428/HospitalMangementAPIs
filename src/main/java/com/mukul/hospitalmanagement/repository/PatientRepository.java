package com.mukul.hospitalmanagement.repository;

import com.mukul.hospitalmanagement.dto.BloodGroupCountResponseEntity;
import com.mukul.hospitalmanagement.entity.Patient;
import com.mukul.hospitalmanagement.entity.type.BloodGroupType;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    // these are jpa query methods = this do everything = finding, sorting
    Patient findByName(String name); // it will work automatically, it creates query by itself
    Patient findByBirthDate(LocalDate birthDate);
    // Patient findByBirthDateOrEmail(LocalDate birthDate, String email); // combined two jpa query methods
    List<Patient> findByBirthDateOrEmail(LocalDate birthDate, String email); // this will return list of patients

    List<Patient> findByBirthDateBetween(LocalDate startDate, LocalDate endDate);

    List<Patient> findByNameContaining(String query);

    List<Patient> findByNameContainingOrderByIdDesc(String query);

    // writing own query instead of jpa query methods
    @Query("Select p from Patient p where p.bloodGroup = ?1") // we are still under jpa so using "bloodGroup" not "blood_group"
    List<Patient> findByBloodGroup(@Param("bloodGroup") BloodGroupType bloodGroup); // returning BloodGroupType and used @Param("bloodGroup") for parameters

    @Query("select p from Patient p where p.birthDate > :birthDate") // used birthDate variable here to avoid sql injection
    List<Patient> findByBornAfterDate(@Param("birthDate") LocalDate birthDate);

//    @Query("select p.bloodGroup, Count(p) from Patient p group by p.bloodGroup") // response will have 2 columns, so used list of array(its type can be anything, so used object instead of string or something else)
//    List<Object[]> countEachBloodGroupType();

    //Or
    // this is called projection in jpql
    // here now using a type BloodGroupCountResponseEntity that will be retuned - a class will be returned
    @Query("select new com.mukul.hospitalmanagement.dto.BloodGroupCountResponseEntity(p.bloodGroup," +
            " Count(p)) from Patient p group by p.bloodGroup")

    List<BloodGroupCountResponseEntity> countEachBloodGroupType();

//    @Query(value = "select * from patient", nativeQuery = true) // native sql query
//    List<Patient> findAllPatients();

    // for pagination
    @Query(value = "select * from patient", nativeQuery = true)
    Page<Patient> findAllPatients(Pageable pageable);

    @Transactional // modify db
    @Modifying // tells jpql that this query will update the database
    @Query("UPDATE Patient p SET p.name = :name where p.id = :id")
    int updateNameWithId(@Param("name") String name, @Param("id") Long id); // used int as return because it will return no. of data affected
}
