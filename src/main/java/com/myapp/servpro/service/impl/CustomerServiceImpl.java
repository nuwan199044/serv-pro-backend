package com.myapp.servpro.service.impl;

import com.myapp.servpro.dto.CustomerDTO;
import com.myapp.servpro.entity.Customer;
import com.myapp.servpro.repository.CustomerRepository;
import com.myapp.servpro.service.CustomerService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public List<CustomerDTO> getAllCustomers() {
        return customerRepository.findAll().stream().map(Customer::mapToCustomerDTO).toList();
    }

    @Override
    public CustomerDTO getCustomerById(Long id) {
        return customerRepository.findById(id)
                .map(Customer::mapToCustomerDTO)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
    }

    @Override
    public CustomerDTO createCustomer(CustomerDTO customer) {
        return customerRepository.save(customer.mapToCustomer()).mapToCustomerDTO();
    }

    @Override
    public CustomerDTO updateCustomer(Long id, CustomerDTO customerDetails) {
        return customerRepository.findById(id)
                .map(existingCustomer -> {
                    if (customerDetails.getCustomerName() != null) {
                        existingCustomer.setCustomerName(customerDetails.getCustomerName());
                    }
                    if (customerDetails.getEmail() != null) {
                        existingCustomer.setEmail(customerDetails.getEmail());
                    }
                    if (customerDetails.getAddress() != null) {
                        existingCustomer.setAddress(customerDetails.getAddress());
                    }
                    if (customerDetails.getContactNo1() != null) {
                        existingCustomer.setContactNo1(customerDetails.getContactNo1());
                    }
                    if (customerDetails.getContactNo2() != null) {
                        existingCustomer.setContactNo2(customerDetails.getContactNo2());
                    }
                    if (customerDetails.getCustomerCode() != null) {
                        existingCustomer.setCustomerCode(customerDetails.getCustomerCode());
                    }
                    if (customerDetails.getIsActive() != null) {
                        existingCustomer.setIsActive(customerDetails.getIsActive());
                    }
                    return customerRepository.save(existingCustomer).mapToCustomerDTO();
                })
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
    }
}
