package com.mukul.hospitalmanagement.service;

import com.mukul.hospitalmanagement.entity.Patient;
import com.mukul.hospitalmanagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    // for running transaction in db
    @Transactional //transaction starts from here and finishes once this method completes(commits transaction at end),
    // if finds any errors in the method then it automatically rollbacks any changes done in database
    public Patient getPatientById(Long id){
        Patient p1 = patientRepository.findById(id).orElseThrow();
        // since we already have p1 in persistence layer, so again call to db will not happen, as it will take cache from persistence layer
        Patient p2 = patientRepository.findById(id).orElseThrow();

        System.out.println(p1==p2); // here both will point to same reference due to persistence layer

        p1.setName("mukul r");
//        patientRepository.save(p1); - we won't require this, because @transactional will automatically save and commit in DB
        // as this p1 is present in persistent state, so dirty check will be done
        return p1;
    }
}
