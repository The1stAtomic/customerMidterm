package saran.spring.banking.service;

import org.springframework.stereotype.Service;
import saran.spring.banking.dto.CustomerRequest;
import saran.spring.banking.dto.CustomerResponse;

import java.util.List;

@Service
public interface CustomerService {
    CustomerResponse saveCustomer(CustomerRequest customerRequest);

    List<CustomerResponse> getAllCustomers();

    CustomerResponse getCustomerById(Long id);

    CustomerResponse updateCustomer(Long id, CustomerRequest customerRequest);

    void deleteCustomer(Long id);
}
