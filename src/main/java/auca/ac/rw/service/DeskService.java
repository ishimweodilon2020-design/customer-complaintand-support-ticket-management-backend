package auca.ac.rw.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import auca.ac.rw.domain.Desk;
import auca.ac.rw.repository.DeskRepository;

@Service
public class DeskService {

    @Autowired
    private DeskRepository deskRepository;

    public String saveDesk(Desk desk) {
        deskRepository.save(desk);
        return "Desk saved successfully";
    }

    public List<Desk> getAllDesks() {
        return deskRepository.findAll();
    }

    public Optional<Desk> getDeskById(UUID id) {
        return deskRepository.findById(id);
    }

    public String updateDesk(UUID id, Desk desk) {
        Optional<Desk> existingDesk = deskRepository.findById(id);

        if (existingDesk.isEmpty()) {
            return "The desk with that id does not exist";
        }

        Desk updatedDesk = existingDesk.get();

        updatedDesk.setDeskNumber(desk.getDeskNumber());
        updatedDesk.setName(desk.getName());

        deskRepository.save(updatedDesk);
        return "Desk updated successfully";
    }

    public String deleteDesk(UUID id) {
        Optional<Desk> existingDesk = deskRepository.findById(id);

        if (existingDesk.isEmpty()) {
            return "The desk with that id does not exist";
        }

        deskRepository.delete(existingDesk.get());
        return "Desk deleted successfully";
    }

    public List<Desk> getFreeDesks() {
        return deskRepository.findFreeDesks();
    }
}