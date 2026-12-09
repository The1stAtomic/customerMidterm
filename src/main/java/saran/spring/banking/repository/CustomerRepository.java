package saran.spring.banking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import saran.spring.banking.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
