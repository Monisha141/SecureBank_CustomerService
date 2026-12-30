package com.secureBank.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
// This DTO contains only information we want to expose to the customer.
public record CustomerResponse(Long customerId,
                               String fullName,
                               String email,
                               String mobileNumber,
                               LocalDate dateOfBirth,
                               String status,
                               LocalDateTime createdAt) {
}
