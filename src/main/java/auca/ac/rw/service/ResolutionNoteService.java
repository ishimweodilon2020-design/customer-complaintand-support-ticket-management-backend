package auca.ac.rw.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import auca.ac.rw.domain.ResolutionNote;
import auca.ac.rw.domain.Ticket;
import auca.ac.rw.domain.TicketStatus;
import auca.ac.rw.repository.ResolutionNoteRepository;
import auca.ac.rw.repository.TicketRepository;

@Service
public class ResolutionNoteService {

    @Autowired
    private ResolutionNoteRepository resolutionNoteRepository;
    
    @Autowired
    private TicketRepository ticketRepository;

    public String saveResolutionNote(
            UUID ticketId, ResolutionNote resolutionNote) {

        Optional<Ticket> existingTicket =
                ticketRepository.findById(ticketId);

        if (existingTicket.isEmpty()) {
            return "The ticket with that id does not exist";
        }

        Ticket ticket = existingTicket.get();

        if (ticket.getStatus() != TicketStatus.RESOLVED) {
            return "Resolution notes are only for RESOLVED tickets";
        }

        resolutionNote.setLoggedDate(LocalDate.now());
        resolutionNote.setTicket(ticket);

        resolutionNoteRepository.save(resolutionNote);

        return "Resolution note saved successfully";
    }
    public List<ResolutionNote> getResolutionNotesByCustomer(
            String customerCode) {

        return resolutionNoteRepository.findByCustomerCode(customerCode);
    }
    
    public String deleteResolutionNote(UUID id) {
        Optional<ResolutionNote> existingResolutionNote =
                resolutionNoteRepository.findById(id);

        if (existingResolutionNote.isEmpty()) {
            return "The resolution note with that id does not exist";
        }

        resolutionNoteRepository.delete(existingResolutionNote.get());

        return "Resolution note deleted successfully";
    }
}