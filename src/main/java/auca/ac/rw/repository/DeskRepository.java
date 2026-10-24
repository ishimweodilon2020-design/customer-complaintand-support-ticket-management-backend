package auca.ac.rw.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import auca.ac.rw.domain.Desk;

public interface DeskRepository extends JpaRepository<Desk, UUID> {
}