package auca.ac.rw.service;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import auca.ac.rw.domain.TicketStatus;
import auca.ac.rw.repository.CustomerRepository;
import auca.ac.rw.repository.DeskRepository;
import auca.ac.rw.repository.ResolutionNoteRepository;
import auca.ac.rw.repository.SupportAgentRepository;
import auca.ac.rw.repository.TicketRepository;

@Service
public class DashboardService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private SupportAgentRepository supportAgentRepository;

    @Autowired
    private DeskRepository deskRepository;

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private ResolutionNoteRepository resolutionNoteRepository;

    public Map<String, Long> getSummary() {
        Map<String, Long> summary = new LinkedHashMap<>();

        summary.put("customers", customerRepository.count());

        summary.put("supportAgents", supportAgentRepository.count());

        summary.put("freeDesks",
                (long) deskRepository.findFreeDesks().size());

        summary.put("ticketsToday",
                ticketRepository.countByOpenedDate(LocalDate.now()));

        summary.put("open",
                ticketRepository.countByStatus(TicketStatus.OPEN));

        summary.put("resolutionNotes",
                resolutionNoteRepository.count());

        return summary;
    }
}