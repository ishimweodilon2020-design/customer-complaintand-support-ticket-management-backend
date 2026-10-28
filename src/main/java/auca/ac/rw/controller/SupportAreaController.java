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
import auca.ac.rw.domain.SupportArea;
import auca.ac.rw.service.SupportAreaService;

@RestController
@RequestMapping("/api/support-areas")
public class SupportAreaController {

    @Autowired
    private SupportAreaService supportAreaService;

    @PostMapping("/save")
    public ResponseEntity<String> saveSupportArea(
            @RequestBody SupportArea supportArea) {

        String response = supportAreaService.saveSupportArea(supportArea);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/all")
    public ResponseEntity<List<SupportArea>> getAllSupportAreas() {
        List<SupportArea> supportAreas =
                supportAreaService.getAllSupportAreas();

        return new ResponseEntity<>(supportAreas, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getSupportAreaById(
            @PathVariable UUID id) {

        Optional<SupportArea> supportArea =
                supportAreaService.getSupportAreaById(id);

        if (supportArea.isPresent()) {
            return new ResponseEntity<>(
                    supportArea.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(
                    "The support area with that id does not exist",
                    HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateSupportArea(
            @PathVariable UUID id,
            @RequestBody SupportArea supportArea) {

        String response =
                supportAreaService.updateSupportArea(id, supportArea);

        if (response.equals(
                "The support area with that id does not exist")) {
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteSupportArea(
            @PathVariable UUID id) {

        String response = supportAreaService.deleteSupportArea(id);

        if (response.equals(
                "The support area with that id does not exist")) {
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        } else {
            return new ResponseEntity<>(response, HttpStatus.OK);
        }
    }

    @GetMapping("/unused")
    public ResponseEntity<List<SupportArea>> getUnusedSupportAreas() {
        List<SupportArea> supportAreas =
                supportAreaService.getUnusedSupportAreas();

        return new ResponseEntity<>(supportAreas, HttpStatus.OK);
    }
}