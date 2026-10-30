package auca.ac.rw.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import auca.ac.rw.domain.Ticket;
import auca.ac.rw.domain.TicketStatus;
import auca.ac.rw.repository.ResolutionNoteRepository;
import auca.ac.rw.repository.TicketRepository;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private ResolutionNoteRepository resolutionNoteRepository;
    public String saveTicket(Ticket ticket) {
        if (ticket.getOpenedDate().isBefore(LocalDate.now())) {
            return "Ticket date cannot be in the past";
        }

        boolean conflict =
                ticketRepository.existsBySupportAgentAndOpenedDateAndStatusNot(
                        ticket.getSupportAgent(),
                        ticket.getOpenedDate(),
                        TicketStatus.DISMISSED);

        if (conflict) {
            return "Support agent already has a ticket assigned on that date";
        }

        ticket.setStatus(TicketStatus.OPEN);

        ticketRepository.save(ticket);
        return "Ticket saved successfully";
    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    public Optional<Ticket> getTicketById(UUID id) {
        return ticketRepository.findById(id);
    }
    public String updateTicket(UUID id, Ticket ticket) {
        Optional<Ticket> existingTicket =
                ticketRepository.findById(id);

        if (existingTicket.isEmpty()) {
            return "The ticket with that id does not exist";
        }

        Ticket updatedTicket = existingTicket.get();

        updatedTicket.setOpenedDate(ticket.getOpenedDate());
        updatedTicket.setSubject(ticket.getSubject());
        updatedTicket.setPriority(ticket.getPriority());
        updatedTicket.setCustomer(ticket.getCustomer());
        updatedTicket.setSupportAgent(ticket.getSupportAgent());

        ticketRepository.save(updatedTicket);
        return "Ticket updated successfully";
    }

    public String deleteTicket(UUID id) {
        Optional<Ticket> existingTicket =
                ticketRepository.findById(id);

        if (existingTicket.isEmpty()) {
            return "The ticket with that id does not exist";
        }

        Ticket ticket = existingTicket.get();

        if (resolutionNoteRepository.existsByTicket(ticket)) {
            return "That ticket has resolution notes, delete them first";
        }

        ticketRepository.delete(ticket);
        return "Ticket deleted successfully";
    }
    public List<Ticket> getTicketsByStatus(TicketStatus status) {
        return ticketRepository.findByStatusOrderByOpenedDateAsc(status);
    }
    public List<Ticket> getTicketsBetweenDates(
            LocalDate start, LocalDate end) {

        return ticketRepository
                .findByOpenedDateBetweenOrderByOpenedDateAsc(start, end);
    }

    public String updateTicketStatus(UUID id, TicketStatus newStatus) {
        Optional<Ticket> existingTicket =
                ticketRepository.findById(id);

        if (existingTicket.isEmpty()) {
            return "The ticket with that id does not exist";
        }

        Ticket ticket = existingTicket.get();
        TicketStatus currentStatus = ticket.getStatus();

        boolean allowed =
                (currentStatus == TicketStatus.OPEN
                        && (newStatus == TicketStatus.ASSIGNED
                        || newStatus == TicketStatus.DISMISSED))
                || (currentStatus == TicketStatus.ASSIGNED
                        && (newStatus == TicketStatus.RESOLVED
                        || newStatus == TicketStatus.DISMISSED));

        if (!allowed) {
            return "Cannot change status from "
                    + currentStatus + " to " + newStatus;
        }

        ticket.setStatus(newStatus);
        ticketRepository.save(ticket);

        return "Ticket status updated successfully";
    }
    public List<Object[]> getTicketCountsByStatus() {
        return ticketRepository.countTicketsByStatus();
    }
    @Transactional
    public String cancelTicketsForDay(
            UUID supportAgentId, LocalDate date) {

        int count = ticketRepository.cancelTicketsForDay(
                supportAgentId,
                date,
                TicketStatus.DISMISSED,
                TicketStatus.RESOLVED);

        return count + " tickets cancelled";
    }
    public Page<Ticket> getTicketsPage(Pageable pageable) {
        return ticketRepository.findAll(pageable);
    }
}