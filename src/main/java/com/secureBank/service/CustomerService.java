package com.secureBank.service;

import com.secureBank.dto.CustomerRegistrationRequest;
import com.secureBank.dto.CustomerResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface CustomerService {

    public CustomerResponse registerCustomer(
            CustomerRegistrationRequest request);


    public CustomerResponse getCustomerById(Long customerId);


    public List<CustomerResponse> getAllCustomers();

    public Page<CustomerResponse> getAllCustomers(
            int page,
            int size,
            String sortBy,
            String direction) ;

}
