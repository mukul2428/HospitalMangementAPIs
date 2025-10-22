package com.mukul.hospitalmanagement;

import com.mukul.hospitalmanagement.dto.BloodGroupCountResponseEntity;
import com.mukul.hospitalmanagement.entity.Patient;
import com.mukul.hospitalmanagement.entity.type.BloodGroupType;
import com.mukul.hospitalmanagement.repository.PatientRepository;
import com.mukul.hospitalmanagement.service.PatientService;
import lombok.ToString;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.time.LocalDate;
import java.util.List;

@SpringBootTest
public class PatientTests {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository(){
        List<Patient> patientList = patientRepository.findAll();
        System.out.println(patientList);
    }

    @Test
    public void testTransactionMethods(){
//        Patient patient = patientService.getPatientById(1L);
//        System.out.println(patient);
        Patient patient = patientRepository.findByName("Diya Patel");
        System.out.println(patient);

        List<Patient> patientList = patientRepository.findByBirthDateOrEmail(LocalDate.of(1988, 3, 15), "diya" +
        ".patel@example.com");
        for(Patient patients: patientList){
            System.out.println(patients);
        }

        List<Patient> patientListName = patientRepository.findByNameContaining("Di");
        for(Patient patients: patientListName){
            System.out.println(patients);
        }

        List<Patient> patientListWithOrder = patientRepository.findByNameContainingOrderByIdDesc("Di");
        for(Patient patients: patientListWithOrder){
            System.out.println(patients);
        }

        List<Patient> patientListWithBloodGroup = patientRepository.findByBloodGroup(BloodGroupType.A_POSITIVE);
        for(Patient patients: patientListWithBloodGroup){
            System.out.println(patients);
        }

        List<Patient> patientListAfterDate = patientRepository.findByBornAfterDate(LocalDate.of(1993, 3, 14));
        for(Patient patients: patientListWithBloodGroup){
            System.out.println(patients);
        }

//        List<Object[]> bloodGroupList = patientRepository.countEachBloodGroupType();
//        for(Object[] objects: bloodGroupList) {
//            System.out.println(objects[0] +" "+ objects[1]);
//        }

        //Or
        List<BloodGroupCountResponseEntity> bloodGroupList = patientRepository.countEachBloodGroupType();
        for(BloodGroupCountResponseEntity bloodGroupCountResponse: bloodGroupList) {
            System.out.println(bloodGroupCountResponse);
        }

//        List<Patient> findAllPatients = patientRepository.findAllPatients();
//        for(Patient patients: findAllPatients) {
//            System.out.println(patients);
//        }

        //or using pagination
        // first page data of size 2 - optimize query using offset
        Page<Patient> patientLists = patientRepository.findAllPatients(PageRequest.of(1, 2, Sort.by("name")));
        for(Patient patients: patientLists) {
            System.out.println(patients);
        }

        int rowsUpdated = patientRepository.updateNameWithId("Arav Sharma", 1L);
        System.out.println(rowsUpdated);
    }
}
