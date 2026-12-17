package kh.edu.istad.stockms.mvc.repository;

import kh.edu.istad.stockms.mvc.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {
}
