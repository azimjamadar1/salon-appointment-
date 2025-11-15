package com.jayesh.Servises;

import javax.transaction.Transactional;

import com.jayesh.dtos.EditCustomerDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jayesh.Credentials.Credentials;
import com.jayesh.daos.CustomerDao;
import com.jayesh.entites.Customers;

import java.util.List;
import java.util.Optional;

@Transactional
@Service
public class CustomerService {

    @Autowired
    private CustomerDao customerDao;

    // Register a new customer
    public Customers registerCustomer(Customers cus) {
        String inputRole = cus.getRole();
        if (inputRole != null && !inputRole.isEmpty()) {
            cus.setRole(inputRole.toUpperCase());
        } else {
            cus.setRole("CUSTOMER");
        }
        cus.setEnabled(1);
        return customerDao.save(cus);
    }

    // Get customer by ID
    public Customers getCustomerById(int id) {
        Optional<Customers> customer = customerDao.findById(id);
        return customer.orElse(null); // return null if not found
    }

    // Get all customers
    public List<Customers> getAllCustomers() {
        return customerDao.findAll();
    }

    // Get customer by email (for login)
    public Customers getCustomerByEmail(String email) {
        return customerDao.findByEmail(email);
    }

    // Update customer
    public Customers updateCustomer(int id, EditCustomerDto dto) {
        Optional<Customers> customerOpt = customerDao.findById(id);
        if(customerOpt.isPresent()) {
            Customers cs = customerOpt.get();

            // Update only the fields from DTO
            cs.setMobileNo(dto.getMobileNo() != null ? dto.getMobileNo() : cs.getMobileNo());
            cs.setBuilding_No(dto.getBuilding_No() != null ? dto.getBuilding_No() : cs.getBuilding_No());
            cs.setArea_Name(dto.getArea_Name() != null ? dto.getArea_Name() : cs.getArea_Name());
            cs.setPincode(dto.getPincode() != 0 ? dto.getPincode() : cs.getPincode());
            cs.setPassword(dto.getPassword() != null ? dto.getPassword() : cs.getPassword());

            // Save the updated entity
            return customerDao.save(cs);
        }
        return null;
    }

    public void deleteCustomer(int id) {
        customerDao.deleteById(id);
    }


}
