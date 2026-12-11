package it.pa.repdgt.shared.repository;

import it.pa.repdgt.shared.entity.RegistroAttivitaEntity;
import it.pa.repdgt.shared.entityenum.JobStatusEnum;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistroAttivitaRepository extends JpaRepository<RegistroAttivitaEntity, Long> {

        Page<RegistroAttivitaEntity> findAllByCodiceFiscale(Pageable pageable, String cfUtenteLoggato);

        Page<RegistroAttivitaEntity> findAllByIdEnteAndIdProgettoAndJobStatus(Pageable pageable, Long idEnte,
                        Long idProgetto, JobStatusEnum jobStatusEnum);

    Page<RegistroAttivitaEntity> findAllByIdEnteAndIdProgetto(Pageable pageable, Long idEnte,
            Long idProgetto);

    Page<RegistroAttivitaEntity> findAllByCodiceFiscaleAndJobStatus(Pageable pageable, String cfUtenteLoggato,
            JobStatusEnum jobStatusEnum);

        Optional<RegistroAttivitaEntity> findByJobUUIDAndJobStatus(String jobUUID, JobStatusEnum success);

    Optional<RegistroAttivitaEntity> findByJobUUID(String jobUUID);

    List<RegistroAttivitaEntity> findByIdEnteAndIdProgettoAndJobStatus(Long idEnte, Long idProgetto,
            JobStatusEnum jobStatusEnum);
}
