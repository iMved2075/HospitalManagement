package com.example.hms.service;

import com.example.hms.models.Appointment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class AppointmentService {

    private static final Logger logger = LoggerFactory.getLogger(AppointmentService.class);

    public List<Appointment> getAppointments() {
        try {
            logger.info("Entering getAppointments method");
            System.out.println("into service layer");
            //interact with repository layer to get data from database
            logger.debug("Successfully processed getAppointments request");
            return null;
        }catch (Exception e){
            logger.error("Error in getAppointments: {}", e.getMessage(), e);
            System.out.println("Error Message: " + e.getMessage());
            return null;
        }
    }

    public Appointment getAppointmentById(long id) {
        try {
            logger.info("Entering getAppointmentById with id: {}", id);
            System.out.println("into service layer to get appointment by id");
            logger.debug("Successfully processed getAppointmentById for id: {}", id);
            return null;
        }catch (Exception e){
            logger.error("Error in getAppointmentById for id {}: {}", id, e.getMessage(), e);
            System.out.println("Error Message: " + e.getMessage());
            return null;
        }
    }

    public Appointment createAppointment(Appointment appointment) {
        try {
            logger.info("Entering createAppointment method");
            System.out.println("into service layer to create appointment");
            logger.debug("Successfully processed createAppointment request");
            return null;
        }catch (Exception e){
            logger.error("Error in createAppointment: {}", e.getMessage(), e);
            System.out.println("Error Message: " + e.getMessage());
            return null;
        }
    }

    public void deleteAppointment(long id) {
        try {
            logger.info("Entering deleteAppointment with id: {}", id);
            System.out.println("into service layer to delete appointment by id");
            logger.debug("Successfully processed deleteAppointment for id: {}", id);
        }catch (Exception e){
            logger.error("Error in deleteAppointment for id {}: {}", id, e.getMessage(), e);
            System.out.println("Error Message: " + e.getMessage());
        }
    }

    public Appointment updateAppointment(long id,Appointment appointment) {
        try {
            logger.info("Entering updateAppointment with id: {}", id);
            System.out.println("into service layer to update appointment by id");
            logger.debug("Successfully processed updateAppointment for id: {}", id);
            return null;
        }catch (Exception e){
            logger.error("Error in updateAppointment for id {}: {}", id, e.getMessage(), e);
            System.out.println("Error Message: " + e.getMessage());
            return null;
        }
    }
}