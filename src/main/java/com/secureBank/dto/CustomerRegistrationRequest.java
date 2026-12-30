package com.secureBank.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record CustomerRegistrationRequest(@NotBlank(message = "Full name is required")
                                          @Size(max = 50)
                                          String fullName,

                                          @NotBlank(message = "Email is required")
                                          @Email(message = "Enter a valid email")
                                          @Size(max = 50)
                                          String email,

                                          @NotBlank(message = "Mobile number is required")
                                          @Pattern(
                                                  regexp = "^[0-9]{10,15}$",
                                                  message = "Mobile number must contain 10 to 15 digits"
                                          )
                                          String mobileNumber,

                                          @NotNull(message = "Date of birth is required")
                                          @Past(message = "Date of birth must be in the past")
                                          LocalDate dateOfBirth,

                                          @NotBlank(message = "Password is required")
                                          @Size(min = 8, max = 72,
                                                  message = "Password must contain 8 to 72 characters")
                                          String password) {
}
