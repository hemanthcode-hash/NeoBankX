package com.neobankx.customer.service;

import com.neobankx.customer.dto.CustomerResponse;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
    public CustomerResponse getCustomer(Long customerId) {
        return new CustomerResponse(customerId, "Demo", "ACTIVE");
    }
}
