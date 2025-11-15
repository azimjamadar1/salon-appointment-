package com.jayesh.Controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jayesh.Servises.CustomerService;
import com.jayesh.dtos.EditCustomerDto;
import com.jayesh.entites.Customers;

@CrossOrigin
@RestController
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // Get all customers
    @GetMapping("/customer")
    public Map<String,Object> getAllUsers() {
        Map<String,Object> result = new HashMap<>();
        try {
            List<Customers> clist = customerService.getAllCustomers();
            result.put("status", "success");
            result.put("data", clist);
        } catch(Exception e) {
            e.printStackTrace();
            result.put("status","error");
            result.put("message", e.getMessage());
        }
        return result;
    }

    // Login by email and password
    @GetMapping("/customer/{email}/{pass}")
    public Map<String,Object> getCustomerByEmail(@PathVariable String email, @PathVariable String pass) {
        Map<String,Object> res = new HashMap<>();
        try {
            Customers cus = customerService.getCustomerByEmail(email);
            if(cus != null && cus.getPassword().equals(pass)) {
                res.put("status", "success");
                res.put("data", cus);
            } else {
                res.put("status", "error");
                res.put("message", "Invalid email or password");
            }
        } catch(Exception e) {
            e.printStackTrace();
            res.put("status", "error");
            res.put("message", e.getMessage());
        }
        return res;
    }

    // Register new customer
    @PostMapping("/register")
    public Map<String,Object> registerCustomer(@RequestBody Customers cus) {
        Map<String,Object> result = new HashMap<>();
        try {
            Customers savedCustomer = customerService.registerCustomer(cus);
            result.put("status", "success");
            result.put("data", savedCustomer);
        } catch(Exception e) {
            e.printStackTrace();
            result.put("status","error");
            result.put("message", e.getMessage());
        }
        return result;
    }

    // Update customer
    @PutMapping("/customer/{cusid}")
    public Map<String,Object> updateUser(@PathVariable int cusid, @RequestBody EditCustomerDto dto) {
        Map<String,Object> result = new HashMap<>();
        try {
            Customers updated = customerService.updateCustomer(cusid, dto);
            if(updated != null) {
                result.put("status", "success");
                result.put("data", updated);
            } else {
                result.put("status", "error");
                result.put("message", "Customer not found");
            }
        } catch(Exception e) {
            e.printStackTrace();
            result.put("status", "error");
            result.put("message", e.getMessage());
        }
        return result;
    }

    // Delete customer
    @DeleteMapping("/customer/{cusid}")
    public Map<String,Object> deleteCustomer(@PathVariable int cusid) {
        Map<String,Object> result = new HashMap<>();
        try {
            customerService.deleteCustomer(cusid);
            result.put("status", "success");
            result.put("message", "Customer deleted");
        } catch(Exception e) {
            e.printStackTrace();
            result.put("status", "error");
            result.put("message", e.getMessage());
        }
        return result;
    }

    // Get customer by ID
    @GetMapping("/customer/{cusid}")
    public Map<String,Object> getCustomerById(@PathVariable int cusid) {
        Map<String,Object> result = new HashMap<>();
        try {
            Customers cus = customerService.getCustomerById(cusid);
            if(cus != null) {
                result.put("status", "success");
                result.put("data", cus);
            } else {
                result.put("status", "error");
                result.put("message", "Customer not found");
            }
        } catch(Exception e) {
            e.printStackTrace();
            result.put("status", "error");
            result.put("message", e.getMessage());
        }
        return result;
    }

}
