package auca.ac.rw.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import auca.ac.rw.domain.Customer;

public interface CustomerRepository
        extends JpaRepository<Customer, UUID> {
}