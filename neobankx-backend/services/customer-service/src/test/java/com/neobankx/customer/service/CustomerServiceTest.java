package com.neobankx.customer.service;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.neobankx.customer.dto.CustomerResponse;

class CustomerServiceTest{
    private final CustomerService customerService=new CustomerService();

    @Test 
    void shouldReturnCustomerDetails(){
        Long customerId = 101L;

        CustomerResponse response = customerService.getCustomer(customerId);

        assertAll(()->assertEquals(101L, response.customerId()),
        () -> assertEquals("Demo", response.name()),
        () -> assertEquals("ACTIVE", response.status())
    );

    }
}