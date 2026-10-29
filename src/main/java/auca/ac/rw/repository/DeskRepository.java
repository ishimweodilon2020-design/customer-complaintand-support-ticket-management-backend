package auca.ac.rw.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import auca.ac.rw.domain.Desk;

public interface DeskRepository extends JpaRepository<Desk, UUID> {

    @Query("SELECT d FROM Desk d "
            + "WHERE NOT EXISTS "
            + "(SELECT a FROM SupportAgent a WHERE a.desk = d) "
            + "ORDER BY d.deskNumber ASC")
    List<Desk> findFreeDesks();
    Optional<Desk> findByDeskNumber(int deskNumber);
}