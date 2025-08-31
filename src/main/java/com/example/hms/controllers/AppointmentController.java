package com.example.hms.controllers;

import com.example.hms.models.Appointment;
import com.example.hms.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @GetMapping
    public List<Appointment> getAllAppointments() {
        System.out.println("Getting all appointments");
        return appointmentService.getAppointments();
    }

    @PostMapping
    public Appointment createAppointment(@RequestBody Appointment appointment) {
        System.out.println("Creating a new appointment");
        return appointmentService.createAppointment(appointment);
    }

    @GetMapping("/{id}")
    public Appointment getAppointmentById(@PathVariable long id) {
        System.out.println("Getting appointment with ID: " + id);
        return appointmentService.getAppointmentById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteAppointmentById(@PathVariable long id) {
        System.out.println("Deleting a appointment with ID: " + id);
        appointmentService.deleteAppointment(id);
    }

    @PutMapping("/{id}")
    public Appointment updateAppointmentById(@PathVariable long id, @RequestBody Appointment appointment) {
        System.out.println("Updating a appointment with ID: " + id);
        return appointmentService.updateAppointment(id, appointment);
    }
}
