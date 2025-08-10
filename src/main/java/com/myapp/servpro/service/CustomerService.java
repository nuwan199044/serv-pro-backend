package com.myapp.servpro.service;

import com.myapp.servpro.dto.CustomerDTO;

import java.util.List;

public interface CustomerService {
    List<CustomerDTO> getAllCustomers();
    
    CustomerDTO getCustomerById(Long id);

    CustomerDTO createCustomer(CustomerDTO customer);

    CustomerDTO updateCustomer(Long id, CustomerDTO customerDetails);
}
