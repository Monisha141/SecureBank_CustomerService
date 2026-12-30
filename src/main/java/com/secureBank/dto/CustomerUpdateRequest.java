package com.secureBank.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record CustomerUpdateRequest(
        @NotBlank(message = "Full name is required")
        @Size(max = 100)
        String fullName,

        @NotBlank(message = "Email is required")
        @Email(message = "Enter a valid email")
        @Size(max = 150)
        String email,

        @NotBlank(message = "Mobile number is required")
        @Pattern(
                regexp = "^[0-9]{10,15}$",
                message = "Mobile number must contain 10 to 15 digits"
        )
        String mobileNumber,

        @NotNull(message = "Date of birth is required")
        @Past(message = "Date of birth must be in the past")
        LocalDate dateOfBirth) {
}
