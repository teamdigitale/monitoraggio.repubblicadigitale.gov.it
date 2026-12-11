package it.pa.repdgt.shared.repository;

import it.pa.repdgt.shared.projection.GetCittadinoProjection;
import it.pa.repdgt.shared.projection.CittadinoServizioProjection;
import it.pa.repdgt.shared.entity.CittadinoEntity;
import it.pa.repdgt.shared.projection.CittadinoProjection;
import it.pa.repdgt.shared.projection.DettaglioServizioSchedaCittadinoProjection;
import it.pa.repdgt.shared.projection.OpenDataCittadinoProjection;
import it.pa.repdgt.shared.projection.OpenDataSqlProjection;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface CittadinoRepository extends JpaRepository<CittadinoEntity, Long> {

	@Query(value = " "
			+ " SELECT DISTINCT"
			+ "	     cit.GENERE as genere                   "
			+ " 		,cit.TITOLO_DI_STUDIO as titoloDiStudio "
			+ " 		,cit.FASCIA_DI_ETA_ID as fasciaDiEta   "
			+ " 		,cit.OCCUPAZIONE as occupazione         "
			+ " 		,prog.POLICY as policy                  "
			+ " 		,ser.ID as servizioId                   "
			+ " 		,ser.NOME as nomeServizio               "
			+ " 		,ser.TIPOLOGIA_SERVIZIO as tipologiaServizio           "
			+ " 		,ser.ID_TEMPLATE_Q3_COMPILATO as idTemplateQ3Compilato "
			+ " 		,sed.ID as sedeId               "
			+ " 		,sed.NOME as nomeSede           "
			+ " 		,sed.COMUNE as comuneSede       "
			+ " 		,sed.PROVINCIA as provinciaSede "
			+ " 		,sed.REGIONE as regioneSede     "
			+ " 		,sed.CAP as capSede             "
			+ " 		,prog.codice as idProgramma     "
			+ " 		,proget.id as idProgetto        "
			+ "        ,ser.data_servizio as dataFruizioneServizio "
			+ " FROM    "
			+ "	cittadino cit "
			+ "	INNER JOIN servizio_x_cittadino sxc "
			+ "	ON cit.ID = sxc.ID_CITTADINO        "
			+ "	INNER JOIN servizio ser             "
			+ "	ON ser.ID = sxc.ID_SERVIZIO         "
			+ "	INNER JOIN sede sed                 "
			+ "	ON sed.ID = ser.ID_SEDE             "
			+ "   	INNER JOIN progetto proget          "
			+ "	ON proget.ID = ser.ID_PROGETTO      "
			+ "    INNER JOIN programma prog           "
			+ " 	ON prog.ID = proget.ID_PROGRAMMA   ", nativeQuery = true)
	List<OpenDataCittadinoProjection> findAllCittadinoServizioSede();

	@Transactional
	@Modifying
	@Query(value = "UPDATE count_download_file"
			+ "     set count = count + 1,"
			+ "		last_download = :currentDate "
			+ "     where nome_file = :nomeFile", nativeQuery = true)
	void updateCountDownload(@Param(value = "nomeFile") String nomeFile,
			@Param(value = "currentDate") Date currentDate);

	@Query(value = "SELECT count as countDownload,"
			+ "     dimensione_file as dimensioneFile,"
			+ "     data_primo_upload as dataPrimoUpload,"
			+ "     data_ultimo_upload as dataUltimoUpload"
			+ "     FROM count_download_file"
			+ "     where nome_file = :nomeFile", nativeQuery = true)
	OpenDataSqlProjection getOpenDataDetails(@Param(value = "nomeFile") String nomeFile);

	@Transactional
	@Modifying
	@Query(value = "UPDATE count_download_file"
			+ "     SET count = 0,"
			+ "     dimensione_file = :dimensioneFile,"
			+ "     data_ultimo_upload = current_date()"
			+ "     WHERE nome_file = :nomeFile", nativeQuery = true)
	void azzeraCountDownloadAndAggiornaDimensioneFile(
			@Param(value = "nomeFile") String nomeFile,
			@Param(value = "dimensioneFile") String dimensioneFile);

	@Query(value = "SELECT s.id as idServizio, s.nome as nomeServizio, s.id_progetto as idProgetto, s.id_facilitatore as codiceFiscaleFacilitatore, qc.id as idQuestionarioCompilato, qc.stato as statoQuestionarioCompilato, s.id_ente as idEnte,sede.nome as nomeSede, sede.provincia as provincia FROM servizio s INNER JOIN servizio_x_cittadino sxc ON s.id = sxc.id_servizio AND s.id_facilitatore = :idFacilitatore AND sxc.id_cittadino = :idCittadino LEFT JOIN sede sede ON s.id_sede = sede.id LEFT JOIN questionario_compilato qc ON qc.id_cittadino = :idCittadino AND qc.facilitatore_id  = :idFacilitatore AND sxc.id_servizio = qc.servizio_id ORDER BY s.nome", nativeQuery = true)
	List<DettaglioServizioSchedaCittadinoProjection> findDettaglioServiziSchedaCittadino(
			@Param("idCittadino") Long idCittadino,
			@Param("idFacilitatore") String idFacilitatore);

	@Query(value = "SELECT "
			+ "       sede.provincia as provincia"
			+ "		FROM "
			+ "			questionario_compilato qc "
			+ "		INNER JOIN "
			+ "			servizio s "
			+ "		ON "
			+ "			qc.servizio_id = s.id "
			+ "		INNER JOIN "
			+ "			sede sede "
			+ "		ON "
			+ "			s.id_sede = sede.id "
			+ "		WHERE "
			+ "			qc.id_cittadino = :idCittadino "
			+ "     LIMIT 1", nativeQuery = true)
	String findProvinciaByIdCittadino(@Param("idCittadino") Long idCittadino);

	Optional<CittadinoEntity> findByCodiceFiscale(String codiceFiscale);

	@Query(value = "SELECT cit.* FROM cittadino cit WHERE cit.codice_fiscale = :codiceFiscale", nativeQuery= true)
	List<CittadinoEntity> findAllByCodiceFiscale(@Param(value="codiceFiscale") String codiceFiscale);

	@Query(value = " "
			+ " SELECT "
			+ "	cit.TIPO_CONFERIMENTO_CONSENSO "
			+ " FROM "
			+ "	cittadino cit "
			+ " WHERE 1=1 "
			+ "	AND cit.CODICE_FISCALE = :codiceFiscaleCittadino "
			+ " ", nativeQuery = true)
	String findConsensoByCodiceFiscaleCittadino(
			@Param(value = "codiceFiscaleCittadino") String codiceFiscaleCittadino);

	@Query(value = " "
			+ " SELECT "
			+ "	* "
			+ " FROM "
			+ "	cittadino cit "
			+ " WHERE (( cit.codice_fiscale <> '' AND cit.codice_fiscale = :codiceFiscale )) "
			+ "	AND cit.id <> :id"
			+ " ", nativeQuery = true)
	List<CittadinoEntity> findCittadinoByCodiceFiscaleOrNumeroDocumentoAndIdDiverso(
			@Param(value = "codiceFiscale") String codiceFiscale,
			@Param(value = "id") Long id);

	@Query(value = " "
			+ " SELECT "
			+ "	count( distinct(sxc.id_cittadino) ) "
			+ " FROM "
			+ "	servizio_x_cittadino sxc "
			+ " INNER JOIN servizio s"
			+ "	ON s.id = sxc.id_servizio "
			+ " WHERE "
			+ "	 1=1"
			+ "	AND s.id_facilitatore = :cfUtenteLoggato "
			+ "	AND sxc.id_cittadino = :idCittadino "
			+ "	AND s.id_ente = :idEnte "
			+ "	AND s.id_progetto = :idProgetto "
			+ " ", nativeQuery = true)
	int isCittadinoAssociatoAFacVol(
			@Param(value = "idCittadino") Long idCittadino,
			@Param(value = "cfUtenteLoggato") String cfUtenteLoggato,
			@Param(value = "idEnte") Long idEnte,
			@Param(value = "idProgetto") Long idProgetto);

    @Query(value =
			"WITH QUESTIONARI AS (\n" +
			"    SELECT\n" +
			"        qc.id_cittadino,\n" +
			"        qc.id,\n" +
			"        qc.data_ora_aggiornamento,\n" +
			"        qc.servizio_id,\n" +
			"        s.id_facilitatore,\n" +
			"        MAX(qc.stato) AS stato\n" +
			"    FROM questionario_compilato qc\n" +
			"    JOIN servizio s ON qc.servizio_id = s.id\n" +
			"    WHERE s.id_facilitatore = :cfUtenteLoggato AND (COALESCE(:idsSedi) IS NULL OR s.id_sede IN (:idsSedi))\n" +
			"	 AND qc.ente_id = :idEnte AND qc.progetto_id = :idProgetto\n" +
			"    GROUP BY qc.id_cittadino, qc.data_ora_aggiornamento, qc.servizio_id\n" +
			")\n" +
			"SELECT\n" +
			"    cit.id AS id,\n" +
			"    cit.data_ora_aggiornamento AS dataUltimoAggiornamento,\n" +
			"    cit.codice_fiscale AS codiceFiscale,\n" +
			"    COUNT(DISTINCT QUESTIONARI.servizio_id) AS numeroServizi,\n" +
			"    COUNT(DISTINCT CASE WHEN QUESTIONARI.stato = 'COMPILATA' AND QUESTIONARI.id_facilitatore = :cfUtenteLoggato THEN QUESTIONARI.id END) AS numeroQuestionariCompilati\n" +
			"FROM cittadino cit\n" +
			"JOIN QUESTIONARI ON QUESTIONARI.id_cittadino = cit.id\n" +
			"WHERE (:criterioRicerca IS NULL OR UPPER(cit.codice_fiscale) = UPPER(:criterioRicerca))\n" +
			"GROUP BY cit.id, cit.data_ora_aggiornamento, cit.codice_fiscale\n" +
			"HAVING COUNT(DISTINCT QUESTIONARI.servizio_id) >= 1\n" +
			"ORDER BY dataUltimoAggiornamento DESC\n",
			countQuery =
			"WITH QUESTIONARI AS (\n" +
			"    SELECT\n" +
			"        qc.id_cittadino,\n" +
			"        qc.id,\n" +
			"        qc.data_ora_aggiornamento,\n" +
			"        qc.servizio_id,\n" +
			"        s.id_facilitatore,\n" +
			"        MAX(qc.stato) AS stato\n" +
			"    FROM questionario_compilato qc\n" +
			"    JOIN servizio s ON qc.servizio_id = s.id\n" +
			"    WHERE s.id_facilitatore = :cfUtenteLoggato AND (COALESCE(:idsSedi) IS NULL OR s.id_sede IN (:idsSedi))\n" +
			"	 AND qc.ente_id = :idEnte AND qc.progetto_id = :idProgetto\n" +
			"    GROUP BY qc.id_cittadino, qc.data_ora_aggiornamento, qc.servizio_id\n" +
			")\n" +
			" SELECT COUNT(*) as total FROM ( \n" +
			"SELECT\n" +
			"    cit.id AS id\n" +
			"FROM cittadino cit\n" +
			"JOIN QUESTIONARI ON QUESTIONARI.id_cittadino = cit.id\n" +
			"WHERE (:criterioRicerca IS NULL OR UPPER(cit.codice_fiscale) = UPPER(:criterioRicerca))\n" +
			"GROUP BY cit.id, cit.data_ora_aggiornamento, cit.codice_fiscale\n" +
			"HAVING COUNT(DISTINCT QUESTIONARI.servizio_id) >= 1\n" +
			") t\n",
			nativeQuery = true)
    Page<CittadinoProjection> findCittadiniByFiltro(
            @Param("criterioRicerca") String criterioRicerca,
			@Param("idProgetto") Long idProgetto,
			@Param("idEnte") Long idEnte,
            @Param("idsSedi") List<String> idsSedi,
            @Param("cfUtenteLoggato") String cfUtenteLoggato,
            Pageable pageable);

	@Query(value = "SELECT DISTINCT c.id as idCittadino, c.codice_fiscale as codiceFiscale, q_c.data_ora_aggiornamento as dataUltimoAggiornamento, q_c.id as idQuestionario, q_c.stato as statoQuestionario FROM servizio s INNER JOIN servizio_x_cittadino s_x_c ON s.ID = s_x_c.id_servizio INNER JOIN cittadino c ON s_x_c.id_cittadino = c.id LEFT JOIN questionario_compilato q_c ON q_c.servizio_id = s.id AND q_c.id_cittadino = c.id WHERE 1=1 AND s.id = :idServizio AND ( :criterioRicercaServizio IS NULL OR UPPER(c.codice_fiscale) = UPPER( :criterioRicercaServizio ) ) AND ( COALESCE( :statiQuestionariFiltro ) IS NULL OR q_c.STATO IN ( :statiQuestionariFiltro ) ) ORDER BY dataUltimoAggiornamento DESC", nativeQuery = true)
	List<CittadinoServizioProjection> findAllCittadiniServizioPaginatiByFiltro(
			@Param(value = "idServizio") Long idServizio,
			@Param(value = "criterioRicercaServizio") String criterioRicercaServizio,
			@Param(value = "statiQuestionariFiltro") List<String> statiQuestionariFiltro);

	@Query(value = " SELECT "
			+ "	DISTINCT c.id as idCittadino,"
			+ "			 c.codice_fiscale as codiceFiscale,"
			+ "			 q_c.id as idQuestionario,"
			+ "			 q_c.stato as statoQuestionario"
			+ " FROM "
			+ "	servizio s "
			+ "	INNER JOIN servizio_x_cittadino s_x_c   "
			+ "	ON s.ID = s_x_c.id_servizio "
			+ "	INNER JOIN cittadino c "
			+ "	ON s_x_c.id_cittadino = c.id"
			+ "	LEFT JOIN questionario_compilato q_c"
			+ "	ON q_c.servizio_id = s.id"
			+ "	AND q_c.id_cittadino = c.id"
			+ " WHERE 1=1 "
			+ "    AND s.id = :idServizio"
			+ "    AND ( :criterioRicercaServizio IS NULL OR UPPER(c.codice_fiscale) = UPPER( :criterioRicercaServizio )) "
			+ "    AND ( COALESCE( :statiQuestionariFiltro  ) IS NULL OR q_c.STATO IN ( :statiQuestionariFiltro ) ) ", nativeQuery = true)
	List<CittadinoServizioProjection> findAllCittadiniServizioByFiltro(
			@Param(value = "idServizio") Long idServizio,
			@Param(value = "criterioRicercaServizio") String criterioRicercaServizio,
			@Param(value = "statiQuestionariFiltro") List<String> statiQuestionariFiltro);

	@Query(value = " SELECT "
			+ "	DISTINCT q_c.STATO"
			+ " FROM "
			+ "	servizio s "
			+ "	INNER JOIN servizio_x_cittadino s_x_c   "
			+ "	ON s.ID = s_x_c.id_servizio "
			+ "	INNER JOIN cittadino c "
			+ "	ON s_x_c.id_cittadino = c.id"
			+ "	INNER JOIN questionario_compilato q_c"
			+ "	ON q_c.servizio_id = s.id"
			+ "	AND q_c.id_cittadino = c.id"
			+ " WHERE 1=1 "
			+ "    AND s.id = :idServizio"
			+ "    AND ( :criterioRicercaServizio IS NULL OR UPPER(c.codice_fiscale) = UPPER( :criterioRicercaServizio )) ", nativeQuery = true)
	List<String> getAllStatiQuestionarioCittadinoServizioDropdown(
			@Param(value = "idServizio") Long idServizio,
			@Param(value = "criterioRicercaServizio") String criterioRicercaServizio);

	@Query(value = " SELECT "
			+ "	id, "
			+ "	codice_fiscale as codiceFiscale, "
			+ " genere as genere, fascia_di_eta_id as fasciaDiEta, titolo_di_Studio as titoloStudio, occupazione as statoOccupazionale, cittadinanza as cittadinanza, provincia_di_domicilio as provinciaDiDomicilio  "
			+ " FROM cittadino "
			+ " WHERE 1=1     "
			+ "AND UPPER(codice_fiscale) = UPPER(:criterioRicerca) "
			+ " ORDER BY codice_fiscale", nativeQuery = true)
	List<GetCittadinoProjection> getAllCittadiniByCodFisc(@Param(value = "criterioRicerca") String criterioRicerca);
}
