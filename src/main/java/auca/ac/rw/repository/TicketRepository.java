package auca.ac.rw.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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
    @Query("SELECT t.status, COUNT(t) FROM Ticket t GROUP BY t.status")
    List<Object[]> countTicketsByStatus();

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("UPDATE Ticket t SET t.status = :dismissed "
            + "WHERE t.supportAgent.id = :supportAgentId "
            + "AND t.openedDate = :date "
            + "AND t.status <> :resolved")
    int cancelTicketsForDay(
            @Param("supportAgentId") UUID supportAgentId,
            @Param("date") LocalDate date,
            @Param("dismissed") TicketStatus dismissed,
            @Param("resolved") TicketStatus resolved);
    long countByOpenedDate(LocalDate openedDate);
    long countByStatus(TicketStatus status);
}