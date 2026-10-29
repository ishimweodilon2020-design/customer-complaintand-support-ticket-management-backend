package auca.ac.rw.controller;

import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import auca.ac.rw.domain.ResolutionNote;
import auca.ac.rw.service.ResolutionNoteService;

@RestController
@RequestMapping("/api/resolution-notes")
public class ResolutionNoteController {

    @Autowired
    private ResolutionNoteService resolutionNoteService;

    @PostMapping("/save")
    public ResponseEntity<String> saveResolutionNote(
            @RequestParam UUID ticketId,
            @RequestBody ResolutionNote resolutionNote) {

        String response = resolutionNoteService.saveResolutionNote(
                ticketId, resolutionNote);

        if (response.equals("The ticket with that id does not exist")) {
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        } else if (response.equals(
                "Resolution notes are only for RESOLVED tickets")) {
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        } else {
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        }
    }

    @GetMapping("/customer/{customerCode}")
    public ResponseEntity<List<ResolutionNote>> getResolutionNotesByCustomer(
            @PathVariable String customerCode) {

        List<ResolutionNote> resolutionNotes =
                resolutionNoteService.getResolutionNotesByCustomer(
                        customerCode);

        return new ResponseEntity<>(resolutionNotes, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteResolutionNote(
            @PathVariable UUID id) {

        String response =
                resolutionNoteService.deleteResolutionNote(id);

        if (response.equals(
                "The resolution note with that id does not exist")) {
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }
}
