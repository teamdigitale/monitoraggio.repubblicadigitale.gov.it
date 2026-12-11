package it.pa.repdgt.shared.repository;

import it.pa.repdgt.shared.entity.QuestionarioCompilatoEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionarioCompilatoRepository extends JpaRepository<QuestionarioCompilatoEntity, String> {

	@Query(value = " "
			+ " SELECT "
			+ "	*"
			+ " FROM "
			+ "	questionario_compilato qc "
			+ " WHERE 1=1"
			+ "	AND qc.ID_CITTADINO = :idCittadino "
			+ "    AND qc.STATO <> 'COMPILATA'        ", nativeQuery = true)
	List<QuestionarioCompilatoEntity> findQuestionariCompilatiByCittadinoAndStatoNonCompilato(
			@Param(value = "idCittadino") Long idCittadino);

	@Query(value = " "
			+ " SELECT "
			+ "	*"
			+ " FROM "
			+ "	questionario_compilato qc "
			+ " WHERE 1=1"
			+ "	AND qc.ID_CITTADINO = :idCittadino "
			+ "    AND qc.SERVIZIO_ID = :idServizio        ", nativeQuery = true)
	List<QuestionarioCompilatoEntity> findQuestionariCompilatiByCittadinoAndServizio(
			@Param(value = "idServizio") Long idServizio,
			@Param(value = "idCittadino") Long idCittadino);

	@Modifying
	@Query(value = " "
			+ " DELETE FROM "
			+ "    questionario_compilato "
			+ " WHERE "
			+ "    SERVIZIO_ID  = :idServizio "
			+ "    AND ID_CITTADINO = :idCittadino ", nativeQuery = true)
	boolean deleteQuestionarioCompilatoByIdServizioAndIdCittadino(
			@Param(value = "idServizio") Long idServizio,
			@Param(value = "idCittadino") Long idCittadino);

	@Modifying
	@Query(value = "DELETE FROM QuestionarioCompilatoEntity qce WHERE qce.idServizio  = :idServizio ")
	void deleteQuestionarioCompilatoByIdServizioJPA(
			@Param(value = "idServizio") Long idServizio);

	@Query(value = "SELECT qce FROM QuestionarioCompilatoEntity qce WHERE qce.idServizio  = :idServizio ")
	List<QuestionarioCompilatoEntity> findByIdServizioJPA(@Param(value = "idServizio") Long idServizio);

	@Query(value = "SELECT qce.* FROM questionario_compilato qce WHERE qce.cod_inserimento = :codInserimento ", nativeQuery = true)
	List<QuestionarioCompilatoEntity> findByCodInserimento(@Param("codInserimento") String codInserimento);

	@Modifying
	@Query(value = "DELETE FROM questionario_compilato qce WHERE qce.cod_inserimento = :codInserimento ", nativeQuery = true)
	void deleteAllByCodInserimento(@Param("codInserimento") String codInserimento);

 
}
