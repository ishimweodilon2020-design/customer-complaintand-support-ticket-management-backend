package auca.ac.rw.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import auca.ac.rw.domain.Desk;
import auca.ac.rw.domain.SupportAgent;
import auca.ac.rw.domain.SupportArea;
import auca.ac.rw.repository.DeskRepository;
import auca.ac.rw.repository.SupportAgentRepository;
import auca.ac.rw.repository.SupportAreaRepository;

@Service
public class SupportAgentService {

    @Autowired
    private SupportAgentRepository supportAgentRepository;

    @Autowired
    private SupportAreaRepository supportAreaRepository;

    @Autowired
    private DeskRepository deskRepository;

    public String saveSupportAgent(SupportAgent supportAgent) {
        supportAgentRepository.save(supportAgent);
        return "Support agent saved successfully";
    }

    public List<SupportAgent> getAllSupportAgents() {
        return supportAgentRepository.findAll();
    }

    public Optional<SupportAgent> getSupportAgentById(UUID id) {
        return supportAgentRepository.findById(id);
    }

    public String updateSupportAgent(
            UUID id, SupportAgent supportAgent) {

        Optional<SupportAgent> existingSupportAgent =
                supportAgentRepository.findById(id);

        if (existingSupportAgent.isEmpty()) {
            return "The support agent with that id does not exist";
        }

        SupportAgent updatedSupportAgent = existingSupportAgent.get();

        updatedSupportAgent.setFirstName(supportAgent.getFirstName());
        updatedSupportAgent.setLastName(supportAgent.getLastName());
        updatedSupportAgent.setEmail(supportAgent.getEmail());
        updatedSupportAgent.setDesk(supportAgent.getDesk());
        updatedSupportAgent.setSupportAreas(supportAgent.getSupportAreas());

        supportAgentRepository.save(updatedSupportAgent);
        return "Support agent updated successfully";
    }

    public String deleteSupportAgent(UUID id) {
        Optional<SupportAgent> existingSupportAgent =
                supportAgentRepository.findById(id);

        if (existingSupportAgent.isEmpty()) {
            return "The support agent with that id does not exist";
        }

        supportAgentRepository.delete(existingSupportAgent.get());
        return "Support agent deleted successfully";
    }

    public List<SupportAgent> getSupportAgentsBySupportArea(String name) {
        return supportAgentRepository.findBySupportAreaName(name);
    }

    @Transactional
    public String addSupportArea(
            UUID supportAgentId, UUID supportAreaId) {

        Optional<SupportAgent> existingSupportAgent =
                supportAgentRepository.findById(supportAgentId);

        if (existingSupportAgent.isEmpty()) {
            return "The support agent with that id does not exist";
        }

        Optional<SupportArea> existingSupportArea =
                supportAreaRepository.findById(supportAreaId);

        if (existingSupportArea.isEmpty()) {
            return "That support area does not exist";
        }

        SupportAgent supportAgent = existingSupportAgent.get();
        SupportArea supportArea = existingSupportArea.get();

        if (supportAgent.getSupportAreas().contains(supportArea)) {
            return "The support agent already has that support area";
        }

        supportAgent.getSupportAreas().add(supportArea);
        supportAgentRepository.save(supportAgent);

        return "Support area added to the support agent";
    }

    @Transactional
    public String changeDesk(UUID supportAgentId, int deskNumber) {
        Optional<SupportAgent> existingSupportAgent =
                supportAgentRepository.findById(supportAgentId);

        if (existingSupportAgent.isEmpty()) {
            return "The support agent with that id does not exist";
        }

        Optional<Desk> existingDesk =
                deskRepository.findByDeskNumber(deskNumber);

        if (existingDesk.isEmpty()) {
            return "The desk with that deskNumber does not exist";
        }

        SupportAgent supportAgent = existingSupportAgent.get();
        Desk newDesk = existingDesk.get();
        Desk currentDesk = supportAgent.getDesk();

        boolean sameDesk = currentDesk != null
                && currentDesk.getId().equals(newDesk.getId());

        if (!sameDesk && supportAgentRepository.existsByDesk(newDesk)) {
            return "That desk is taken by another support agent";
        }

        supportAgent.setDesk(newDesk);
        supportAgentRepository.save(supportAgent);

        return "Desk changed successfully";
    }
}