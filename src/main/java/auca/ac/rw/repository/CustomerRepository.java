package auca.ac.rw.repository;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import auca.ac.rw.domain.Customer;

public interface CustomerRepository
        extends JpaRepository<Customer, UUID> {

    List<Customer> findByLastNameIgnoreCaseOrderByFirstNameAsc(
            String lastName);

    @Query("SELECT DISTINCT t.customer FROM Ticket t "
            + "WHERE t.supportAgent.id = :supportAgentId")
    List<Customer> findCustomersBySupportAgentId(
            @Param("supportAgentId") UUID supportAgentId);
}