package it.pa.repdgt.shared.repository;

import it.pa.repdgt.shared.entity.QuestionarioTemplateEntity;
import java.util.List;
import java.util.Optional;
import javax.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionarioTemplateSqlRepository extends JpaRepository<QuestionarioTemplateEntity, String> {

	@Query(value = "SELECT * "
			+ "FROM questionario_template qt "
			+ "	INNER JOIN programma_x_questionario_template pxqt "
			+ "		ON pxqt.QUESTIONARIO_TEMPLATE_ID  = qt.ID "
			+ "WHERE pxqt.PROGRAMMA_ID = :idProgramma "
			+ "AND pxqt.STATO = 'ATTIVO' ", 
			nativeQuery = true)
	List<QuestionarioTemplateEntity> findQuestionariByIdProgramma(@Param("idProgramma") Long idProgramma);

	@Query(value = "SELECT * "
			+ "FROM questionario_template "
			+ "WHERE default_rfd = true", 
			nativeQuery = true)
	QuestionarioTemplateEntity findQuestionarioTemplateByPolicyRFD();

	
	@Query(value = "SELECT * "
			+ "FROM questionario_template "
			+ "WHERE default_scd = true", 
			nativeQuery = true)
	QuestionarioTemplateEntity findQuestionarioTemplateByPolicySCD();

	@Query(value = ""
			+ " SELECT "
			+ "		count(*) "
			+ " FROM "
			+ "		questionario_template qt "
			+ " WHERE 1=1 "
			+ "   AND ( "
			+ "			:criterioRicerca IS NULL  "	
	        + "			OR qt.ID LIKE :criterioRicerca "
	        + "	   		OR UPPER(qt.NOME) LIKE UPPER( :criterioRicerca ) "
            + "   ) "
            + "	  AND  ( :statoQuestionario IS NULL  OR  qt.stato = :statoQuestionario )",
			nativeQuery = true)
	Long countQuestionarioTemplateByFiltro(
			@Param(value = "criterioRicerca")   String criterioRicerca,
			@Param(value = "statoQuestionario") String statoQuestionario
		);

 
	
	@Query(value = ""
			+ " SELECT "
			+ "		qt.* , "
			+ "     case "
			+ "     when qt.default_rfd = true "
			+ "     then '1' "
			+ "     else '2' "
			+ "     end as rfd,  "
			+ "     case "
			+ "     when qt.default_scd = true "
			+ "     then '1' "
			+ "     else '2' "
			+ "     end as scd"
			+ " FROM "
			+ "		questionario_template qt "
			+ " WHERE 1=1 "
			+ "   AND ( "
			+ "			:criterioRicerca IS NULL  "	
	        + "			OR qt.ID LIKE :criterioRicerca "
	        + "	   		OR UPPER(qt.NOME) LIKE UPPER( :criterioRicerca ) "
            + "   ) "
            + "	  AND  ( :statoQuestionario IS NULL  OR  qt.stato = :statoQuestionario )"
            + "   ORDER BY rfd,scd ,data_ora_aggiornamento desc"
            + "	  LIMIT :currPage, :pageSize",
			nativeQuery = true)
	List<QuestionarioTemplateEntity> findAllByFiltro(
			@Param(value = "criterioRicerca")   String criterioRicerca,
			@Param(value = "statoQuestionario") String statoQuestionario,
			@Param(value = "currPage") Integer currPage,
			@Param(value = "pageSize") Integer pageSize
		);

 
	
	@Query(value = ""
			+ " SELECT "
			+ "		qt.* "
			+ " FROM "
			+ "		questionario_template qt "
			+ " WHERE 1=1 "
			+ "   AND ( "
			+ "			:criterioRicerca IS NULL  "	
			+ "			OR qt.ID LIKE :criterioRicerca "
			+ "	   		OR UPPER(qt.NOME) LIKE UPPER( :criterioRicerca ) "
			+ "   ) "
			+ "	  AND  ( :statoQuestionario IS NULL  OR  qt.stato = :statoQuestionario )",
			nativeQuery = true)
	List<QuestionarioTemplateEntity> findAllByFiltro(
			@Param(value = "criterioRicerca")   String criterioRicerca,
			@Param(value = "statoQuestionario") String statoQuestionario
		);

 
	
	@Query(value = ""
			+ " SELECT "
			+ "		DISTINCT qt.stato "
			+ " FROM "
			+ "		questionario_template qt "
			+ " WHERE 1=1 "
			+ "   AND ( "
			+ "			:criterioRicerca IS NULL  "	
	        + "			OR qt.ID LIKE :criterioRicerca "
	        + "	   		OR UPPER(qt.NOME) LIKE UPPER( :criterioRicerca ) "
            + "   ) "
            + "	  AND  ( :statoQuestionario IS NULL  OR  qt.stato = :statoQuestionario )",
			nativeQuery = true)
	List<String> findAllStatiDropdownByFiltro(
			@Param(value = "criterioRicerca")   String criterioRicerca,
			@Param(value = "statoQuestionario") String statoQuestionario
		);

 
	
	@Query(value = ""
			+ " SELECT "
			+ "		qt.* "
			+ " FROM "
			+ "		programma_x_questionario_template pqt "
			+ "		INNER JOIN questionario_template qt "
			+ "		ON qt.id = pqt.questionario_template_id "
			+ " WHERE 1=1 "
			+ "   AND pqt.stato = 'ATTIVO'"
			+ "   AND pqt.programma_id = :idProgramma"
			+ "   AND ( "
			+ "			:criterioRicerca IS NULL  "
	        + "			OR UPPER(qt.id) LIKE UPPER(:criterioRicerca) "
	        + "	   		OR UPPER(qt.nome) LIKE UPPER( :criterioRicerca ) "
            + "   ) "
            + "	  AND  ( :statoQuestionario IS NULL  OR  qt.stato = :statoQuestionario )"
            + "	  LIMIT :currPage, :pageSize",
			nativeQuery = true)
	List<QuestionarioTemplateEntity> findQuestionariTemplateByIdProgrammaAndFiltro(
			@Param(value = "idProgramma") Long idProgramma,
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "statoQuestionario") String statoQuestionario,
			@Param(value = "currPage") Integer currPage,
			@Param(value = "pageSize") Integer pageSize
		);

	
	@Query(value = ""
			+ " SELECT "
			+ "		qt.* "
			+ " FROM "
			+ "		programma_x_questionario_template pqt "
			+ "		INNER JOIN questionario_template qt "
			+ "		ON qt.id = pqt.questionario_template_id "
			+ " WHERE 1=1 "
			+ "   AND pqt.stato = 'ATTIVO'"
			+ "   AND pqt.programma_id = :idProgramma"
			+ "   AND ( "
			+ "			:criterioRicerca IS NULL  "
	        + "			OR UPPER(qt.id) LIKE UPPER(:criterioRicerca) "
	        + "	   		OR UPPER(qt.nome) LIKE UPPER( :criterioRicerca ) "
            + "   ) "
            + "	  AND  ( :statoQuestionario IS NULL  OR  qt.stato = :statoQuestionario )",
			nativeQuery = true)
	List<QuestionarioTemplateEntity> findQuestionariTemplateByIdProgrammaAndFiltro(
			@Param(value = "idProgramma") Long idProgramma,
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "statoQuestionario") String statoQuestionario
		);

	
	@Query(value = ""
			+ " SELECT "
			+ "		qt.stato "
			+ " FROM "
			+ "		programma_x_questionario_template pqt "
			+ "		INNER JOIN questionario_template qt "
			+ "		ON qt.id = pqt.questionario_template_id "
			+ " WHERE 1=1 "
			+ "   AND pqt.stato = 'ATTIVO'"
			+ "   AND pqt.programma_id = :idProgramma"
			+ "   AND ( "
			+ "			:criterioRicerca IS NULL  "
	        + "			OR UPPER(qt.id) LIKE UPPER(:criterioRicerca) "
	        + "	   		OR UPPER(qt.nome) LIKE UPPER( :criterioRicerca ) "
            + "   ) "
            + "	  AND  ( :statoQuestionario IS NULL  OR  qt.stato = :statoQuestionario )",
			nativeQuery = true)
	List<String> findStatiDropdownByIdProgrammaAndFiltro(
			@Param(value = "idProgramma") Long idProgramma,
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "statoQuestionario") String statoQuestionario
		);

	@Query(value ="SELECT * "
			+ "FROM questionario_template qt "
			+ "WHERE qt.DEFAULT_SCD = true ",
			nativeQuery = true)
	List<QuestionarioTemplateEntity> findQuestionariSCD();

	@Query(value ="SELECT * "
			+ "FROM questionario_template qt "
			+ "WHERE qt.DEFAULT_RFD = true ",
			nativeQuery = true)
	List<QuestionarioTemplateEntity> findQuestionariRFD();

	@Query(value = ""
			+ " SELECT "
			+ "		qt.* "
			+ " FROM "
			+ "		questionario_template qt "
			+ " WHERE 1=1 "
			+ "   AND qt.default_scd = TRUE "
			+ "   AND ( "
			+ "			:criterioRicerca IS NULL  "
	        + "			OR qt.id LIKE :criterioRicerca "
	        + "	   		OR UPPER(qt.nome) LIKE UPPER( :criterioRicerca ) "
            + "   ) "
            + "	  AND  ( :statoQuestionario IS NULL  OR  qt.stato = :statoQuestionario )"
            + "	  LIMIT :currPage, :pageSize",
			nativeQuery = true)
	List<QuestionarioTemplateEntity> findQuestionariTemplateByDefaultPolicySCDAndFiltro(
			@Param("criterioRicerca") String criterioRicerca,
			@Param("statoQuestionario") String statoQuestionario,
			@Param("currPage") Integer currPage,
			@Param("pageSize") Integer pageSize);

	
	@Query(value = ""
			+ " SELECT "
			+ "		qt.* "
			+ " FROM "
			+ "		programma_x_questionario_template pqt "
			+ "		INNER JOIN questionario_template qt "
			+ "		ON qt.id = pqt.QUESTIONARIO_TEMPLATE_ID "
			+ " WHERE 1=1 "
			+ "   AND pqt.stato = 'ATTIVO' "
			+ "   AND qt.default_scd = TRUE "
			+ "   AND ( "
			+ "			:criterioRicerca IS NULL  "
			+ "			OR qt.id LIKE :criterioRicerca "
			+ "	   		OR UPPER(qt.nome) LIKE UPPER( :criterioRicerca ) "
			+ "   ) "
			+ "	  AND  ( :statoQuestionario IS NULL  OR  qt.stato = :statoQuestionario )",
			nativeQuery = true)
	List<QuestionarioTemplateEntity> findQuestionariTemplateByDefaultPolicySCDAndFiltro(
			@Param("criterioRicerca") String criterioRicerca,
			@Param("statoQuestionario") String statoQuestionario);

	
	@Query(value = ""
			+ " SELECT "
			+ "		qt.stato "
			+ " FROM "
			+ "		questionario_template qt "
			+ " WHERE 1=1 "
			+ "   AND qt.default_scd = TRUE "
			+ "   AND ( "
			+ "			:criterioRicerca IS NULL  "
	        + "			OR qt.id LIKE :criterioRicerca "
	        + "	   		OR UPPER(qt.nome) LIKE UPPER( :criterioRicerca ) "
            + "   ) "
            + "	  AND  ( :statoQuestionario IS NULL  OR  qt.stato = :statoQuestionario )",
			nativeQuery = true)
	List<String> findStatiDropdownByDefaultPolicySCDAndFiltro(
			@Param("criterioRicerca") String criterioRicerca,
			@Param("statoQuestionario") String statoQuestionario);

	@Query(value = "SELECT * "
			+ "FROM questionario_template "
			+ "WHERE default_rfd = true ", 
			nativeQuery = true)
	Optional<QuestionarioTemplateEntity> findQuestionarioTemplateDefaultRFD();

	@Query(value = "SELECT * "
			+ "FROM questionario_template "
			+ "WHERE default_scd = true ", 
			nativeQuery = true)
	Optional<QuestionarioTemplateEntity> findQuestionarioTemplateDefaultSCD();

	@Query(value = ""
			+ " SELECT "
			+ "		qt.* "
			+ " FROM "
			+ "		progetto pgt "
			+ "		INNER JOIN programma pgm "
			+ "		ON pgm.ID = pgt.ID_PROGRAMMA"
			+ "		INNER JOIN programma_x_questionario_template pqt"
			+ "		ON pqt.PROGRAMMA_ID = pgm.ID"
			+ " WHERE 1=1 "
			+ "		AND pgt.ID = :idProgetto",
			nativeQuery = true)
	List<QuestionarioTemplateEntity> findQuestionarioTemplateByIdProgetto(
			@Param(value = "idProgetto") Long idProgetto
		);

	Optional<QuestionarioTemplateEntity> findByNome(String nomeQuestionarioTemplate);

	@Query(value = ""
			+ " SELECT * "
			+ "	FROM questionario_template qt "
			+ "	WHERE qt.nome = :nomeQuestionarioTemplate "
			+ "		AND qt.id <> :idQuestionarioTemplate",
			nativeQuery = true)
	Optional<QuestionarioTemplateEntity> findQuestionarioTemplateByNomeAndIdDiverso(
			@Param("nomeQuestionarioTemplate") String nomeQuestionarioTemplate,
			@Param("idQuestionarioTemplate") String idQuestionarioTemplate);

	@Query(value = "SELECT count(*)"
			+ "		FROM "
			+ "			programma_x_questionario_template pxq  "
			+ "		WHERE 1=1"
			+ "			AND pxq.questionario_template_id = :idQuestionarioTemplate "
			+ "			AND pxq.programma_id  = :idProgramma ",
			nativeQuery = true)
	int isQuestionarioAssociatoAProfilo(
			@Param("idQuestionarioTemplate") @NotNull String idQuestionarioTemplate, 
			@Param("idProgramma") Long idProgramma);

	@Query(value = "SELECT *"
			+ "		FROM "
			+ "		programma_x_questionario_template pxq"
			+ "		INNER JOIN programma"
			+ "			ON programma.id = pxq.programma_id"
			+ "		WHERE 1=1"
			+ "		AND pxq.questionario_template_id = :idQuestionarioTemplate"
			+ "		AND programma.policy = 'SCD' ",
			nativeQuery = true)
	int isQuestionarioAssociatoADSCU(@Param("idQuestionarioTemplate") @NotNull String idQuestionarioTemplate);
}
