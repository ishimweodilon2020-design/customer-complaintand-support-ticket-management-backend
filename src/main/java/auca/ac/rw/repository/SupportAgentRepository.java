package auca.ac.rw.repository;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import auca.ac.rw.domain.Desk;
import auca.ac.rw.domain.SupportAgent;

public interface SupportAgentRepository
        extends JpaRepository<SupportAgent, UUID> {

    @Query("SELECT DISTINCT a FROM SupportAgent a "
            + "JOIN a.supportAreas s "
            + "WHERE LOWER(s.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<SupportAgent> findBySupportAreaName(
            @Param("name") String name);

    boolean existsByDesk(Desk desk);
}