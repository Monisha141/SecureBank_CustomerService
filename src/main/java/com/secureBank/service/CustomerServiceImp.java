package com.secureBank.service;

import com.secureBank.dto.CustomerRegistrationRequest;
import com.secureBank.dto.CustomerResponse;
import com.secureBank.dto.CustomerUpdateRequest;
import com.secureBank.entity.Customer;
import com.secureBank.exception.CustomerAlreadyExistsException;
import com.secureBank.repository.CustomerRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.secureBank.exception.CustomerNotFoundException;

import java.util.List;

@Service
public class CustomerServiceImp implements CustomerService {


    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    public CustomerServiceImp(
            CustomerRepository customerRepository,
            PasswordEncoder passwordEncoder) {

        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public CustomerResponse registerCustomer(
            CustomerRegistrationRequest request) {

        // 1. Normalize customer information
        String email = request.email().trim().toLowerCase();
        String mobile = request.mobileNumber().trim();

        // 2. Check duplicate email
        if (customerRepository.existsByEmail(email)) {
            throw new CustomerAlreadyExistsException(
                    "Email already registered"
            );
        }

        // 3. Check duplicate mobile number
        if (customerRepository.existsByMobileNumber(mobile)) {
            throw new CustomerAlreadyExistsException(
                    "Mobile number already registered"
            );
        }

        // 4. Create Customer entity
        Customer customer = new Customer();

        customer.setFullName(request.fullName().trim());
        customer.setEmail(email);
        customer.setMobileNumber(mobile);
        customer.setDateOfBirth(request.dateOfBirth());

        // 5. Hash password
        customer.setPasswordHash(
                passwordEncoder.encode(request.password())
        );

        // 6. Save customer in database
        Customer savedCustomer = customerRepository.save(customer);

        // 7. Return safe response
        return new CustomerResponse(
                savedCustomer.getCustomerId(),
                savedCustomer.getFullName(),
                savedCustomer.getEmail(),
                savedCustomer.getMobileNumber(),
                savedCustomer.getDateOfBirth(),
                savedCustomer.getStatus().name(),
                savedCustomer.getCreatedAt()
        );
    }


    public CustomerResponse getCustomerById(Long customerId) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with ID: " + customerId
                        )
                );

        return new CustomerResponse(
                customer.getCustomerId(),
                customer.getFullName(),
                customer.getEmail(),
                customer.getMobileNumber(),
                customer.getDateOfBirth(),
                customer.getStatus().name(),
                customer.getCreatedAt()
        );
    }

    public List<CustomerResponse> getAllCustomers() {

        List<Customer> customers = customerRepository.findAll();

        return customers.stream()
                .map(customer -> new CustomerResponse(
                        customer.getCustomerId(),
                        customer.getFullName(),
                        customer.getEmail(),
                        customer.getMobileNumber(),
                        customer.getDateOfBirth(),
                        customer.getStatus().name(),
                        customer.getCreatedAt()
                ))
                .toList();
    }


    public Page<CustomerResponse> getAllCustomers(
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort.Direction sortDirection =
                direction.equalsIgnoreCase("desc")
                        ? Sort.Direction.DESC
                        : Sort.Direction.ASC;

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortDirection, sortBy)
        );

        Page<Customer> customerPage =
                customerRepository.findAll(pageable);

        return customerPage.map(customer ->
                new CustomerResponse(
                        customer.getCustomerId(),
                        customer.getFullName(),
                        customer.getEmail(),
                        customer.getMobileNumber(),
                        customer.getDateOfBirth(),
                        customer.getStatus().name(),
                        customer.getCreatedAt()
                )
        );
    }


    @Transactional
    public CustomerResponse updateCustomer(
            Long customerId,
            CustomerUpdateRequest request) {

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new CustomerNotFoundException(
                                "Customer not found with ID: " + customerId
                        )
                );

        String email = request.email().trim().toLowerCase();
        String mobile = request.mobileNumber().trim();

        if (customerRepository.existsByEmail(email)
                && !customer.getEmail().equalsIgnoreCase(email)) {

            throw new CustomerAlreadyExistsException(
                    "Email already registered"
            );
        }

        if (customerRepository.existsByMobileNumber(mobile)
                && !customer.getMobileNumber().equals(mobile)) {

            throw new CustomerAlreadyExistsException(
                    "Mobile number already registered"
            );
        }

        customer.setFullName(request.fullName().trim());
        customer.setEmail(email);
        customer.setMobileNumber(mobile);
        customer.setDateOfBirth(request.dateOfBirth());

        Customer updatedCustomer = customerRepository.save(customer);

        return new CustomerResponse(
                updatedCustomer.getCustomerId(),
                updatedCustomer.getFullName(),
                updatedCustomer.getEmail(),
                updatedCustomer.getMobileNumber(),
                updatedCustomer.getDateOfBirth(),
                updatedCustomer.getStatus().name(),
                updatedCustomer.getCreatedAt()
        );
    }


}
