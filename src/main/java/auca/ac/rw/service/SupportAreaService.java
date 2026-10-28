package auca.ac.rw.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import auca.ac.rw.domain.SupportArea;
import auca.ac.rw.repository.SupportAreaRepository;

@Service
public class SupportAreaService {

    @Autowired
    private SupportAreaRepository supportAreaRepository;

    public String saveSupportArea(SupportArea supportArea) {
        supportAreaRepository.save(supportArea);
        return "Support area saved successfully";
    }

    public List<SupportArea> getAllSupportAreas() {
        return supportAreaRepository.findAll();
    }

    public Optional<SupportArea> getSupportAreaById(UUID id) {
        return supportAreaRepository.findById(id);
    }

    public String updateSupportArea(UUID id, SupportArea supportArea) {
        Optional<SupportArea> existingSupportArea =
                supportAreaRepository.findById(id);

        if (existingSupportArea.isEmpty()) {
            return "The support area with that id does not exist";
        }

        SupportArea updatedSupportArea = existingSupportArea.get();
        updatedSupportArea.setName(supportArea.getName());

        supportAreaRepository.save(updatedSupportArea);
        return "Support area updated successfully";
    }

    public String deleteSupportArea(UUID id) {
        Optional<SupportArea> existingSupportArea =
                supportAreaRepository.findById(id);

        if (existingSupportArea.isEmpty()) {
            return "The support area with that id does not exist";
        }

        supportAreaRepository.delete(existingSupportArea.get());
        return "Support area deleted successfully";
    }

    public List<SupportArea> getUnusedSupportAreas() {
        return supportAreaRepository.findUnusedSupportAreas();
    }
}