package com.secureBank.controller;

import com.secureBank.dto.CustomerRegistrationRequest;
import com.secureBank.dto.CustomerResponse;
import com.secureBank.service.CustomerServiceImp;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerServiceImp customerService;

    public CustomerController(CustomerServiceImp customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/register")
    public ResponseEntity<CustomerResponse> registerCustomer(
            @Valid @RequestBody CustomerRegistrationRequest request) {

        CustomerResponse response =
                customerService.registerCustomer(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerResponse> getCustomerById(
            @PathVariable Long customerId) {

        CustomerResponse response =
                customerService.getCustomerById(customerId);

        return ResponseEntity.ok(response);
    }

//    @GetMapping
//    public ResponseEntity<List<CustomerResponse>> getAllCustomers() {
//
//        List<CustomerResponse> customers =
//                customerService.getAllCustomers();
//
//        return ResponseEntity.ok(customers);
//    }



    @GetMapping
    public ResponseEntity<Page<CustomerResponse>> getAllCustomers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "customerId") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        if (page < 0 || size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "Page must be non-negative and size must be between 1 and 100"
            );
        }

        if (!Set.of(
                "customerId", "fullName", "email",
                "mobileNumber", "dateOfBirth", "createdAt"
        ).contains(sortBy)) {
            throw new IllegalArgumentException("Invalid sorting field");
        }

        if (!direction.equalsIgnoreCase("asc")
                && !direction.equalsIgnoreCase("desc")) {
            throw new IllegalArgumentException("Invalid sorting direction");
        }

        Page<CustomerResponse> customers =
                customerService.getAllCustomers(
                        page, size, sortBy, direction
                );

        return ResponseEntity.ok(customers);
    }

}
