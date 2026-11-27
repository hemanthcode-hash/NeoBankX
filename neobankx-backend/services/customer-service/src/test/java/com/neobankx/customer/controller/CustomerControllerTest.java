package com.neobankx.customer.controller;

import com.neobankx.customer.dto.CustomerResponse;
import com.neobankx.customer.service.CustomerService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CustomerControllerTest {
    @Mock
    private CustomerService customerService;

    @InjectMocks
    private CustomerController customerController;

    @Test
    void shouldReturnById(){
        CustomerResponse expected =
                new CustomerResponse(101L, "Demo", "ACTIVE");

        when(customerService.getCustomer(101L))
                .thenReturn(expected);

        CustomerResponse actual =
                customerController.getCustomer(101L);

        assertEquals(expected, actual);

        verify(customerService).getCustomer(101L);

    }

}
