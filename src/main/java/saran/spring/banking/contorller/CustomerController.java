package saran.spring.banking.contorller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import saran.spring.banking.dto.CustomerRequest;
import saran.spring.banking.dto.CustomerResponse;
import saran.spring.banking.service.CustomerService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService customerService;

    @PostMapping
    public CustomerResponse createCustomer(@RequestBody CustomerRequest customerRequest) {
        return customerService.saveCustomer(customerRequest);
    }

    @GetMapping
    public List<CustomerResponse> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/{id}")
    public  CustomerResponse getCustomer(@PathVariable Long id) {
        return  customerService.getCustomerById(id);
    }

    @PutMapping("/{id}")
    public CustomerResponse updateCustomer(@PathVariable Long id, @RequestBody CustomerRequest customerRequest) {
        return  customerService.updateCustomer(id, customerRequest);
    }

    @DeleteMapping("/{id}")
    public  String deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
        return "Deleted successfully";
    }
}
