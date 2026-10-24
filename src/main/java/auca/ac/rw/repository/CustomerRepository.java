package auca.ac.rw.repository;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import auca.ac.rw.domain.Customer;

public interface CustomerRepository
        extends JpaRepository<Customer, UUID> {

    List<Customer> findByLastNameIgnoreCaseOrderByFirstNameAsc(
            String lastName);
}