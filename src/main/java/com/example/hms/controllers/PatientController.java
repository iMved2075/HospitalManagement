package com.example.hms.controllers;

import com.example.hms.models.Patient;
import com.example.hms.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @GetMapping
    public List<Patient> getAllPatients() {
        System.out.println("Getting all patients");
        return patientService.getPatients();
    }

    @PostMapping
    public Patient createPatient(@RequestBody Patient patient) {
        System.out.println("Creating a new patient");
        return patientService.createPatient(patient);
    }

    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable long id) {
        System.out.println("Getting patient with ID: " + id);
        return patientService.getPatientById(id);
    }

    @DeleteMapping("/{id}")
    public void deletePatientById(@PathVariable long id) {
        System.out.println("Deleting a patient with ID: " + id);
        patientService.deletePatient(id);
    }

    @PutMapping("/{id}")
    public Patient updatePatientById(@PathVariable long id, @RequestBody Patient patient) {
        System.out.println("Updating a patient with ID: " + id);
        return patientService.updatePatient(id,patient);
    }
}
