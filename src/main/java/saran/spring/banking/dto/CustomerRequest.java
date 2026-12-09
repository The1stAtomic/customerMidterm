package saran.spring.banking.dto;

import java.time.LocalDate;

public record CustomerRequest(
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        LocalDate dateOfBirth,
        String address,
        String nationalId
) {
}
