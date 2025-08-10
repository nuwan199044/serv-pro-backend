package com.myapp.servpro.dto;

import com.myapp.servpro.entity.Customer;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class CustomerDTO {

    private Long customerId;
    private String address;
    private String contactNo1;
    private String contactNo2;
    private String email;
    private LocalDateTime createdDate;
    private String customerCode;
    private String customerName;
    private Integer isActive;

    public Customer mapToCustomer() {
        return Customer.builder()
                .address(this.address)
                .contactNo1(this.contactNo1)
                .contactNo2(this.contactNo2)
                .email(this.email)
                .createdDate(LocalDateTime.now())
                .customerCode(this.customerCode)
                .customerName(this.customerName)
                .isActive(this.isActive)
                .build();
    }

}
