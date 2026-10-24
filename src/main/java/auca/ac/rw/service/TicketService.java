package auca.ac.rw.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import auca.ac.rw.domain.Ticket;
import auca.ac.rw.domain.TicketStatus;
import auca.ac.rw.repository.TicketRepository;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    public String saveTicket(Ticket ticket) {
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
        updatedTicket.setStatus(ticket.getStatus());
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

        ticketRepository.delete(existingTicket.get());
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
}