package saran.spring.banking.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import saran.spring.banking.dto.CustomerRequest;
import saran.spring.banking.dto.CustomerResponse;
import saran.spring.banking.entity.Customer;
import saran.spring.banking.repository.CustomerRepository;
import saran.spring.banking.service.CustomerService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;

    @Override
    public CustomerResponse saveCustomer(CustomerRequest customerRequest) {
        Customer customer = new Customer();
        customer.setFirstName(customerRequest.firstName());
        customer.setLastName(customerRequest.lastName());
        customer.setEmail(customerRequest.email());
        customer.setPhoneNumber(customerRequest.phoneNumber());
        customer.setDateOfBirth(customerRequest.dateOfBirth());
        customer.setAddress(customerRequest.address());
        customer.setNationalId(customerRequest.nationalId());

        return CustomerResponse.fromCustomer(this.customerRepository.save(customer));
    }

    @Override
    public List<CustomerResponse> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(CustomerResponse::fromCustomer)
                .toList();
    }

    @Override
    public CustomerResponse getCustomerById(Long id) {
        return CustomerResponse.fromCustomer(findCustomerOrThrow(id));
    }

    @Override
    public CustomerResponse updateCustomer(Long id, CustomerRequest customerRequest) {
        Customer existingCustomer = findCustomerOrThrow(id);
        existingCustomer.setFirstName(customerRequest.firstName());
        existingCustomer.setLastName(customerRequest.lastName());
        existingCustomer.setEmail(customerRequest.email());
        existingCustomer.setPhoneNumber(customerRequest.phoneNumber());
        existingCustomer.setDateOfBirth(customerRequest.dateOfBirth());
        existingCustomer.setAddress(customerRequest.address());
        existingCustomer.setNationalId(customerRequest.nationalId());

        return CustomerResponse.fromCustomer(this.customerRepository.save(existingCustomer));
    }

    @Override
    public void deleteCustomer(Long id) {
        customerRepository.delete(findCustomerOrThrow(id));
    }

    private Customer findCustomerOrThrow(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Customer not found with id: " + id));
    }
}
