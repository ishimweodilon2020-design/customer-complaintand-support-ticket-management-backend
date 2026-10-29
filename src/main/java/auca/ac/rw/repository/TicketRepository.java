package auca.ac.rw.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import auca.ac.rw.domain.SupportAgent;
import auca.ac.rw.domain.Ticket;
import auca.ac.rw.domain.TicketStatus;

public interface TicketRepository extends JpaRepository<Ticket, UUID> {

    List<Ticket> findByStatusOrderByOpenedDateAsc(TicketStatus status);
   
    List<Ticket> findByOpenedDateBetweenOrderByOpenedDateAsc(
            LocalDate start, LocalDate end);
            
    boolean existsBySupportAgentAndOpenedDateAndStatusNot(
            SupportAgent supportAgent,
            LocalDate openedDate,
            TicketStatus status);
}