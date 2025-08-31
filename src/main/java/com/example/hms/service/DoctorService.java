package com.example.hms.service;

import com.example.hms.models.Doctor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class DoctorService {

    private static final Logger logger = LoggerFactory.getLogger(DoctorService.class);

    public List<Doctor> getDoctors() {
        try {
            logger.info("Entering getDoctors method");
            System.out.println("into service layer");
            //interact with repository layer to get data from database
            logger.debug("Successfully processed getDoctors request");
            return null;
        }catch (Exception e){
            System.out.println("Error Message: " + e.getMessage());
            logger.error("An error occurred while fetching all the doctors : {}", e.getMessage(), e);
            return null;
        }
    }

    public Doctor getDoctorById(long id) {
        try {
            logger.info("Entering getDoctorById with id: {}", id);
            System.out.println("into service layer to get doctor by id");
            logger.debug("Successfully processed getDoctorById for id: {}", id);
            return null;
        }catch (Exception e){
            System.out.println("Error Message: " + e.getMessage());
            logger.error("An error occurred while getting the doctor with Id {} : {}", id, e.getMessage(), e);
            return null;
        }
    }

    public Doctor createDoctor(Doctor doctor) {
        try {
            logger.info("Entering createDoctor method");
            System.out.println("into service layer to create doctor");
            logger.debug("Successfully processed createDoctor request");
            return null;
        }catch (Exception e){
            System.out.println("Error Message: " + e.getMessage());
            logger.error("An error occurred while creating the doctor : {}", e.getMessage(), e);
            return null;
        }
    }

    public void deleteDoctor(long id) {
        try {
            logger.info("Entering deleteDoctor with id: {}", id);
            System.out.println("into service layer to delete doctor by id");
            logger.debug("Successfully processed deleteDoctor for id: {}", id);
        }catch (Exception e){
            System.out.println("Error Message: " + e.getMessage());
            logger.error("An error occurred while deleting the doctor by Id {} : {}", id, e.getMessage(), e);
        }
    }

    public Doctor updateDoctor(long id,Doctor doctor) {
        try {
            logger.info("Entering updateDoctor with id: {}", id);
            System.out.println("into service layer to update doctor by id");
            logger.debug("Successfully processed updateDoctor for id: {}", id);
            return null;
        }catch (Exception e){
            System.out.println("Error Message: " + e.getMessage());
            logger.error("An error occurred while updating the doctor by Id {} : {}", id, e.getMessage(), e);
            return null;
        }
    }
}
