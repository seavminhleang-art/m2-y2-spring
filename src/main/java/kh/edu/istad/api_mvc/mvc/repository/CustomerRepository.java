package kh.edu.istad.api_mvc.mvc.repository;

import kh.edu.istad.api_mvc.mvc.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {
}
