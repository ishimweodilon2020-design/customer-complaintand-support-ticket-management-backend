package auca.ac.rw.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import auca.ac.rw.domain.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, UUID> {
}