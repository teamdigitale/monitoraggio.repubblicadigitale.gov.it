package it.pa.repdgt.shared.repository;

import it.pa.repdgt.shared.entity.AssistenzaTematicheEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AssistenzaTematicheRepository extends JpaRepository<AssistenzaTematicheEntity, Long> {

    List<AssistenzaTematicheEntity> findAll();
}
