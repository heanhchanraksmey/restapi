package kh.edu.istad.stockMS.repository;

import kh.edu.istad.stockMS.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerRepository
        extends JpaRepository<Customer, UUID> {
}
