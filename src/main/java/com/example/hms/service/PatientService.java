package com.example.hms.service;

import com.example.hms.models.Patient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    private static final Logger logger = LoggerFactory.getLogger(PatientService.class);

    public List<Patient> getPatients() {
        try {
            logger.info("Entering getPatients method");
            System.out.println("into service layer");
            //interact with repository layer to get data from database
            logger.debug("Successfully processed getPatients request");
            return null;
        }catch (Exception e){
            System.out.println("Error Message: " + e.getMessage());
            logger.error("An error occurred while fetching all the patients : {}", e.getMessage(), e);
            return null;
        }
    }

    public Patient getPatientById(long id) {
        try {
            logger.info("Entering getPatientById with id: {}", id);
            System.out.println("into service layer to get patient by id");
            logger.debug("Successfully processed getPatientById for id: {}", id);
            return null;
        }catch (Exception e){
            System.out.println("Error Message: " + e.getMessage());
            logger.error("An error occurred while getting the data with Id {} : {}", id, e.getMessage(), e);
            return null;
        }
    }

    public Patient createPatient(Patient patient) {
        try {
            logger.info("Entering createPatient method");
            System.out.println("into service layer to create patient");
            logger.debug("Successfully processed createPatient request");
            return null;
        }catch (Exception e){
            System.out.println("Error Message: " + e.getMessage());
            logger.error("An error occurred while creating the patient : {}", e.getMessage(), e);
            return null;
        }
    }

    public void deletePatient(long id) {
        try {
            logger.info("Entering deletePatient with id: {}", id);
            System.out.println("into service layer to delete patient by id");
            logger.debug("Successfully processed deletePatient for id: {}", id);
        }catch (Exception e){
            System.out.println("Error Message: " + e.getMessage());
            logger.error("An error occurred while deleting the patient by Id {} : {}", id, e.getMessage(), e);
        }
    }

    public Patient updatePatient(long id,Patient patient) {
        try {
            logger.info("Entering updatePatient with id: {}", id);
            System.out.println("into service layer to update patient by id");
            logger.debug("Successfully processed updatePatient for id: {}", id);
            return null;
        }catch (Exception e){
            System.out.println("Error Message: " + e.getMessage());
            logger.error("An error occurred while updating the patient by Id {} : {}", id, e.getMessage(), e);
            return null;
        }
    }
}