package it.pa.repdgt.shared.repository;

import it.pa.repdgt.shared.entity.ProgrammaXQuestionarioTemplateEntity;
import it.pa.repdgt.shared.entity.key.ProgrammaXQuestionarioTemplateKey;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProgrammaXQuestionarioTemplateRepository extends JpaRepository<ProgrammaXQuestionarioTemplateEntity, ProgrammaXQuestionarioTemplateKey> {

	@Query(value = ""
			+ "SELECT * "
			+ "	FROM "
			+ " programma_x_questionario_template pxqt "
			+ " WHERE "
			+ " pxqt.PROGRAMMA_ID = :idProgramma ",
			nativeQuery = true)
	List<ProgrammaXQuestionarioTemplateEntity> getAssociazioneQuestionarioTemplateByIdProgramma(@Param(value = "idProgramma") Long idProgramma);

	@Query(value = ""
				 + " SELECT "
				 + "	* "
				 + " FROM "
				 + "	programma_x_questionario_template pxqt "
				 + " WHERE 1=1 "
				 + " 	AND pxqt.PROGRAMMA_ID = :idProgramma "
				 + " AND STATO = 'ATTIVO'",
		   nativeQuery = true)
	List<ProgrammaXQuestionarioTemplateEntity> findByIdProgramma(
			@Param(value = "idProgramma") Long idProgramma);

	@Modifying
	@Query(value = ""
			 + " DELETE "
			 + " FROM   "
			 + "	programma_x_questionario_template pxqt "
			 + " WHERE 1=1 "
			 + " 	AND pxqt.questionario_template_id = :idQuestionarioTemplate ",
	   nativeQuery = true)
	void deleteByQuestionarioTemplate(@Param(value = "idQuestionarioTemplate") String idQuestionarioTemplate);
}
