package com.example.hms.controllers;

import com.example.hms.models.Bill;
import com.example.hms.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bills")
public class BillingController {

    @Autowired
    private BillService billService;

    @GetMapping
    public List<Bill> getAllBills() {
        System.out.println("Getting all bills");
        return billService.getBills();
    }

    @PostMapping
    public Bill createBill(@RequestBody Bill bill) {
        System.out.println("Creating a new bill");
        return billService.createBill(bill);
    }

    @GetMapping("/{id}")
    public Bill getBillById(@PathVariable long id) {
        System.out.println("Getting bill with ID: " + id);
        return billService.getBillById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteBillById(@PathVariable long id) {
        System.out.println("Deleting a bill with ID: " + id);
        billService.deleteBill(id);
    }

    @PutMapping("/{id}")
    public Bill updateBillById(@PathVariable long id, @RequestBody Bill bill) {
        System.out.println("Updating a bill with ID: " + id);
        return billService.updateBill(id, bill);
    }
}
