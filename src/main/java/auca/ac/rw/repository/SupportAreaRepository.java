package auca.ac.rw.repository;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import auca.ac.rw.domain.SupportArea;

public interface SupportAreaRepository
        extends JpaRepository<SupportArea, UUID> {

    @Query("SELECT s FROM SupportArea s WHERE s.supportAgents IS EMPTY")
    List<SupportArea> findUnusedSupportAreas();
}