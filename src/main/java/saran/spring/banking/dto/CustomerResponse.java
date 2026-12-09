package saran.spring.banking.dto;

import saran.spring.banking.entity.Customer;

import java.time.LocalDate;

public record CustomerResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        LocalDate dateOfBirth,
        String address,
        String nationalId
) {
    public static CustomerResponse fromCustomer(Customer customer) {
        return  new CustomerResponse(
                customer.getId(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getEmail(),
                customer.getPhoneNumber(),
                customer.getDateOfBirth(),
                customer.getAddress(),
                customer.getNationalId()
        );
    }
}
