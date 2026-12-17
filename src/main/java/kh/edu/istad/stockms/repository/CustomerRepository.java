package kh.edu.istad.stockms.repository;

import kh.edu.istad.stockms.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}
