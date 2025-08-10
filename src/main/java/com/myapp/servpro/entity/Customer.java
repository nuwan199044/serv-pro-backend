package com.myapp.servpro.entity;

import com.myapp.servpro.dto.CustomerDTO;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "customer")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Long customerId;

    @Column(name = "address")
    private String address;

    @Column(name = "contact_no_1")
    private String contactNo1;

    @Column(name = "contact_no_2")
    private String contactNo2;

    @Column(name = "email")
    private String email;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @Column(name = "customer_code")
    private String customerCode;

    @Column(name = "customer_name")
    private String customerName;

    @Column(name = "is_active")
    private Integer isActive;

    public CustomerDTO mapToCustomerDTO() {
        return CustomerDTO.builder()
                .customerId(this.customerId)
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
