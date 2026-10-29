package auca.ac.rw.repository;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import auca.ac.rw.domain.ResolutionNote;
import auca.ac.rw.domain.Ticket;

public interface ResolutionNoteRepository
        extends JpaRepository<ResolutionNote, UUID> {
    @Query("SELECT n FROM ResolutionNote n "
            + "WHERE n.ticket.customer.customerCode = :customerCode "
            + "ORDER BY n.loggedDate DESC")
    List<ResolutionNote> findByCustomerCode(
            @Param("customerCode") String customerCode);
    boolean existsByTicket(Ticket ticket);
}