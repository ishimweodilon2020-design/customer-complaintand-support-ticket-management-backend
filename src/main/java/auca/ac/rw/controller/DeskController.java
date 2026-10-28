package auca.ac.rw.controller;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import auca.ac.rw.domain.Desk;
import auca.ac.rw.service.DeskService;

@RestController
@RequestMapping("/api/desks")
public class DeskController {

    @Autowired
    private DeskService deskService;

    @PostMapping("/save")
    public ResponseEntity<String> saveDesk(@RequestBody Desk desk) {
        String response = deskService.saveDesk(desk);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Desk>> getAllDesks() {
        List<Desk> desks = deskService.getAllDesks();

        return new ResponseEntity<>(desks, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getDeskById(@PathVariable UUID id) {
        Optional<Desk> desk = deskService.getDeskById(id);

        if (desk.isPresent()) {
            return new ResponseEntity<>(desk.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(
                    "The desk with that id does not exist",
                    HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateDesk(
            @PathVariable UUID id,
            @RequestBody Desk desk) {

        String response = deskService.updateDesk(id, desk);

        if (response.equals("The desk with that id does not exist")) {
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteDesk(@PathVariable UUID id) {
        String response = deskService.deleteDesk(id);

        if (response.equals("The desk with that id does not exist")) {
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

    @GetMapping("/free")
    public ResponseEntity<List<Desk>> getFreeDesks() {
        List<Desk> desks = deskService.getFreeDesks();

        return new ResponseEntity<>(desks, HttpStatus.OK);
    }
}