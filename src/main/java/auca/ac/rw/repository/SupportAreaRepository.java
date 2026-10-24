package auca.ac.rw.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import auca.ac.rw.domain.SupportArea;

public interface SupportAreaRepository
        extends JpaRepository<SupportArea, UUID> {
}