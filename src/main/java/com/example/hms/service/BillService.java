package com.example.hms.service;

import com.example.hms.models.Bill;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class BillService {

    private static final Logger logger = LoggerFactory.getLogger(BillService.class);

    public List<Bill> getBills() {
        try {
            logger.info("Entering getBills method");
            System.out.println("into service layer");
            //interact with repository layer to get data from database
            logger.debug("Successfully processed getBills request");
            return null;
        }catch (Exception e){
            System.out.println("Error Message: " + e.getMessage());
            logger.error("An error occurred while fetching all the bills : {}", e.getMessage(), e);
            return null;
        }
    }

    public Bill getBillById(long id) {
        try {
            logger.info("Entering getBillById with id: {}", id);
            System.out.println("into service layer to get bill by id");
            logger.debug("Successfully processed getBillById for id: {}", id);
            return null;
        }catch (Exception e){
            System.out.println("Error Message: " + e.getMessage());
            logger.error("An error occurred while getting the bill with Id {} : {}", id, e.getMessage(), e);
            return null;
        }
    }

    public Bill createBill(Bill bill) {
        try {
            logger.info("Entering createBill method");
            System.out.println("into service layer to create bill");
            logger.debug("Successfully processed createBill request");
            return null;
        }catch (Exception e){
            System.out.println("Error Message: " + e.getMessage());
            logger.error("An error occurred while creating the bill : {}", e.getMessage(), e);
            return null;
        }
    }

    public void deleteBill(long id) {
        try {
            logger.info("Entering deleteBill with id: {}", id);
            System.out.println("into service layer to delete bill by id");
            logger.debug("Successfully processed deleteBill for id: {}", id);
        }catch (Exception e){
            System.out.println("Error Message: " + e.getMessage());
            logger.error("An error occurred while deleting the bill by Id {} : {}", id, e.getMessage(), e);
        }
    }

    public Bill updateBill(long id,Bill bill) {
        try {
            logger.info("Entering updateBill with id: {}", id);
            System.out.println("into service layer to update bill by id");
            logger.debug("Successfully processed updateBill for id: {}", id);
            return null;
        }catch (Exception e){
            System.out.println("Error Message: " + e.getMessage());
            logger.error("An error occurred while updating the bill by Id {} : {}", id, e.getMessage(), e);
            return null;
        }
    }
}
