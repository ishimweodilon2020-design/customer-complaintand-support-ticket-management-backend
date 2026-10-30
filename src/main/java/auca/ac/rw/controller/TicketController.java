package auca.ac.rw.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import auca.ac.rw.domain.Ticket;
import auca.ac.rw.domain.TicketStatus;
import auca.ac.rw.service.TicketService;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;
    @PostMapping("/save")
    public ResponseEntity<String> saveTicket(
            @RequestBody Ticket ticket) {

        String response = ticketService.saveTicket(ticket);

        if (response.equals("Ticket date cannot be in the past")) {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        } else if (response.equals(
                "Support agent already has a ticket assigned on that date")) {
            return new ResponseEntity<>(response, HttpStatus.CONFLICT);
        } else {
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<Ticket>> getAllTickets() {
        List<Ticket> tickets = ticketService.getAllTickets();

        return new ResponseEntity<>(tickets, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTicketById(
            @PathVariable UUID id) {

        Optional<Ticket> ticket = ticketService.getTicketById(id);

        if (ticket.isPresent()) {
            return new ResponseEntity<>(ticket.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(
                    "The ticket with that id does not exist",
                    HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateTicket(
            @PathVariable UUID id,
            @RequestBody Ticket ticket) {

        String response = ticketService.updateTicket(id, ticket);

        if (response.equals("The ticket with that id does not exist")) {
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteTicket(
            @PathVariable UUID id) {

        String response = ticketService.deleteTicket(id);

        if (response.equals("The ticket with that id does not exist")) {
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        } else if (response.equals(
                "That ticket has resolution notes, delete them first")) {
            return new ResponseEntity<>(response, HttpStatus.CONFLICT);
        } else {
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

    @GetMapping("/by-status")
    public ResponseEntity<List<Ticket>> getTicketsByStatus(
            @RequestParam TicketStatus status) {

        List<Ticket> tickets = ticketService.getTicketsByStatus(status);

        return new ResponseEntity<>(tickets, HttpStatus.OK);
    }

    @GetMapping("/between")
    public ResponseEntity<List<Ticket>> getTicketsBetweenDates(
            @RequestParam String start,
            @RequestParam String end) {

        LocalDate startDate = LocalDate.parse(start);
        LocalDate endDate = LocalDate.parse(end);

        List<Ticket> tickets =
                ticketService.getTicketsBetweenDates(startDate, endDate);

        return new ResponseEntity<>(tickets, HttpStatus.OK);
    }
    @PatchMapping("/{id}/status")
    public ResponseEntity<String> updateTicketStatus(
            @PathVariable UUID id,
            @RequestParam TicketStatus status) {

        String response = ticketService.updateTicketStatus(id, status);

        if (response.equals("The ticket with that id does not exist")) {
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        } else if (response.equals("Ticket status updated successfully")) {
            return new ResponseEntity<>(response, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
    }
    @GetMapping("/stats/by-status")
    public ResponseEntity<List<Object[]>> getTicketCountsByStatus() {
        List<Object[]> counts = ticketService.getTicketCountsByStatus();

        return new ResponseEntity<>(counts, HttpStatus.OK);
    }
    @PatchMapping("/cancel-day")
    public ResponseEntity<String> cancelTicketsForDay(
            @RequestParam UUID supportAgentId,
            @RequestParam String date) {

        LocalDate ticketDate = LocalDate.parse(date);

        String response = ticketService.cancelTicketsForDay(
                supportAgentId, ticketDate);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    @GetMapping("/page")
    public ResponseEntity<Page<Ticket>> getTicketsPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "openedDate,desc") String sort) {

        String[] sortParts = sort.split(",");

        String property = sortParts[0];

        Sort.Direction direction = Sort.Direction.ASC;

        if (sortParts.length > 1) {
            direction = Sort.Direction.fromString(sortParts[1]);
        }

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(direction, property));

        Page<Ticket> tickets = ticketService.getTicketsPage(pageable);

        return new ResponseEntity<>(tickets, HttpStatus.OK);
    }
}