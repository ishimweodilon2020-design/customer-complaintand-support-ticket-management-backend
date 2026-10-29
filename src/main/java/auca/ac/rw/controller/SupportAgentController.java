package auca.ac.rw.controller;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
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
import auca.ac.rw.domain.SupportAgent;
import auca.ac.rw.service.SupportAgentService;

@RestController
@RequestMapping("/api/support-agents")
public class SupportAgentController {

    @Autowired
    private SupportAgentService supportAgentService;

    @PostMapping("/save")
    public ResponseEntity<String> saveSupportAgent(
            @RequestBody SupportAgent supportAgent) {

        String response =
                supportAgentService.saveSupportAgent(supportAgent);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<SupportAgent>> getAllSupportAgents() {
        List<SupportAgent> supportAgents =
                supportAgentService.getAllSupportAgents();

        return new ResponseEntity<>(supportAgents, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getSupportAgentById(
            @PathVariable UUID id) {

        Optional<SupportAgent> supportAgent =
                supportAgentService.getSupportAgentById(id);

        if (supportAgent.isPresent()) {
            return new ResponseEntity<>(
                    supportAgent.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(
                    "The support agent with that id does not exist",
                    HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateSupportAgent(
            @PathVariable UUID id,
            @RequestBody SupportAgent supportAgent) {

        String response =
                supportAgentService.updateSupportAgent(id, supportAgent);

        if (response.equals(
                "The support agent with that id does not exist")) {
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteSupportAgent(
            @PathVariable UUID id) {

        String response = supportAgentService.deleteSupportAgent(id);

        if (response.equals(
                "The support agent with that id does not exist")) {
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

    @GetMapping("/by-support-area")
    public ResponseEntity<List<SupportAgent>> getSupportAgentsBySupportArea(
            @RequestParam String name) {

        List<SupportAgent> supportAgents =
                supportAgentService.getSupportAgentsBySupportArea(name);

        return new ResponseEntity<>(supportAgents, HttpStatus.OK);
    }

    @PutMapping("/{supportAgentId}/support-areas/{supportAreaId}")
    public ResponseEntity<String> addSupportArea(
            @PathVariable UUID supportAgentId,
            @PathVariable UUID supportAreaId) {

        String response = supportAgentService.addSupportArea(
                supportAgentId, supportAreaId);

        if (response.equals(
                "The support agent with that id does not exist")
                || response.equals("That support area does not exist")) {
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        } else if (response.equals(
                "The support agent already has that support area")) {
            return new ResponseEntity<>(response, HttpStatus.CONFLICT);
        } else {
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }


    @PatchMapping("/{supportAgentId}/desk")
    public ResponseEntity<String> changeDesk(
            @PathVariable UUID supportAgentId,
            @RequestParam int deskNumber) {

        String response =
                supportAgentService.changeDesk(supportAgentId, deskNumber);

        if (response.equals(
                "The support agent with that id does not exist")
                || response.equals(
                "The desk with that deskNumber does not exist")) {
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        } else if (response.equals(
                "That desk is taken by another support agent")) {
            return new ResponseEntity<>(response, HttpStatus.CONFLICT);
        } else {
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }
}
