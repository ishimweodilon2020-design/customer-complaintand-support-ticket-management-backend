package auca.ac.rw.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import auca.ac.rw.domain.SupportAgent;
import auca.ac.rw.repository.SupportAgentRepository;

@Service
public class SupportAgentService {

    @Autowired
    private SupportAgentRepository supportAgentRepository;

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
}