package com.example.hms.controllers;

import com.example.hms.models.Doctor;
import com.example.hms.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @GetMapping
    public List<Doctor> getAllDoctors() {
        System.out.println("Getting all doctors");
        return doctorService.getDoctors();
    }

    @PostMapping
    public Doctor createDoctor(@RequestBody Doctor doctor) {
        System.out.println("Creating a new doctor");
        return doctorService.createDoctor(doctor);
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable long id) {
        System.out.println("Getting doctor with ID: " + id);
        return doctorService.getDoctorById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteDoctorById(@PathVariable long id) {
        System.out.println("Deleting a doctor with ID: " + id);
        doctorService.deleteDoctor(id);
    }

    @PutMapping("/{id}")
    public Doctor updateDoctorById(@PathVariable long id, @RequestBody Doctor doctor) {
        System.out.println("Updating a doctor with ID: " + id);
        return doctorService.updateDoctor(id, doctor);
    }
}
