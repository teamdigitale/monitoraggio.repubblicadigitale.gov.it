package it.pa.repdgt.shared.repository;

import it.pa.repdgt.shared.entity.EnteSedeProgettoFacilitatoreEntity;
import it.pa.repdgt.shared.entity.key.EnteSedeProgettoFacilitatoreKey;
import it.pa.repdgt.shared.projection.EnteProjection;
import it.pa.repdgt.shared.projection.ProgettoEnteProjection;
import it.pa.repdgt.shared.projection.SedeProjection;
import it.pa.repdgt.shared.projection.UtenteFacilitatoreProjection;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface EnteSedeProgettoFacilitatoreRepository extends JpaRepository<EnteSedeProgettoFacilitatoreEntity, EnteSedeProgettoFacilitatoreKey> {

	@Query(value = "SELECT * "
			+ " FROM "
			+ " ente_sede_progetto_facilitatore "
			+ " WHERE 1=1 "
			+ " AND "
			+ " ID_PROGETTO = :idProgetto "
			+ " AND "
			+ " RUOLO_UTENTE = :codiceRuolo "
			+ " AND "
			+ " STATO_UTENTE =  'ATTIVO' "
			+ " AND "
			+ " ID_FACILITATORE != :codiceFiscaleUtente",
			nativeQuery = true)
	List<EnteSedeProgettoFacilitatoreEntity> findAltriFacilitatoriAttivi(@Param("codiceFiscaleUtente") String codiceFiscaleUtente, @Param("idProgetto") Long idProgetto, @Param("codiceRuolo") String codiceRuolo);

	@Query(value = "SELECT *\n" + 
					"FROM ente_sede_progetto_facilitatore\n" + 
					"WHERE 1 = 1\n" + 
					"AND (ID_PROGETTO,ID_ENTE,ID_SEDE) <> (:idProgetto, :idEnte, :idSede)\n" + 
					"AND RUOLO_UTENTE = :codiceRuolo\n" + 
					"AND id_facilitatore = :codiceFiscaleUtente\n" +
					"AND stato_utente <> 'TERMINATO'",
			nativeQuery = true)
	List<EnteSedeProgettoFacilitatoreEntity> findAltreAssociazioni(@Param("idProgetto") Long idProgetto, @Param("idEnte") Long idEnte, @Param("idSede") Long idSede, @Param("codiceFiscaleUtente") String codiceFiscaleUtente, @Param("codiceRuolo") String codiceRuolo);

	@Query(value = " SELECT * FROM "
			 + "	ente_sede_progetto_facilitatore espf"
			 + " WHERE 1=1 "
			 + "	AND ID_ENTE = :idEnte"
			 + "	AND ID_SEDE = :idSede "
			 + "	AND ID_PROGETTO = :idProgetto "
	   , nativeQuery = true)
	List<EnteSedeProgettoFacilitatoreEntity> findAllFacilitatoriByEnteAndSedeAndProgetto(
			@Param("idEnte") Long idEnte, 
			@Param("idSede") Long idSede, 
			@Param("idProgetto") Long idProgetto
		);

	@Modifying
	@Query(value = "DELETE FROM ente_sede_progetto_facilitatore espf "
			+ "WHERE espf.ID_ENTE = :idEnte "
			+ "		AND espf.ID_PROGETTO = :idProgetto ",
			nativeQuery = true)
	void cancellazioneAssociazioniEnteSedeProgettoFacilitatoreByIdEnteAndIdProgetto(
			@Param("idEnte") Long idEnte,
			@Param("idProgetto") Long idProgetto);

	@Query(value = "SELECT * "
			+ "FROM ente_sede_progetto_facilitatore espf "
			+ "WHERE espf.ID_ENTE = :idEnte "
			+ "		AND espf.ID_PROGETTO = :idProgetto ", 
			nativeQuery =  true)
	List<EnteSedeProgettoFacilitatoreEntity> getFacilitatoriByIdEnteAndIdProgetto(@Param("idEnte") Long idEnte, @Param("idProgetto") Long idProgetto);

	@Query(value = "SELECT COUNT(*) "
			+ "FROM ente_sede_progetto_facilitatore espf "
			+ "WHERE espf.ID_FACILITATORE = :facilitatore "
			+ "		AND espf.RUOLO_UTENTE = :codiceRuolo ", 
			nativeQuery = true)
	int countAssociazioniFacilitatoreAndVolontario(@Param("facilitatore") String facilitatore, @Param("codiceRuolo") String codiceRuolo);

	@Query(value = "SELECT COUNT(*) > 0 "
    + "FROM ente_sede_progetto_facilitatore espf "
    + "WHERE espf.id_facilitatore = :codiceFiscale "
    + "AND espf.ruolo_utente = 'VOL' AND espf.stato_utente IN ('ATTIVO','NON ATTIVO')",
    nativeQuery = true)
	int hasRuoloVolontarioValido(@Param("codiceFiscale") String codiceFiscale);

	@Query(value = "SELECT COUNT(*) > 0 "
    + "FROM ente_sede_progetto_facilitatore espf "
    + "WHERE espf.id_facilitatore = :codiceFiscale "
    + "AND espf.ruolo_utente = 'FAC' AND espf.stato_utente IN ('ATTIVO','NON ATTIVO')",
    nativeQuery = true)
	int hasRuoloFacilitatoreValido(@Param("codiceFiscale") String codiceFiscale);

	
	@Query(value = "SELECT DISTINCT espf.ID_PROGETTO "
			+ "		FROM ente_sede_progetto_facilitatore espf "
			+ "		WHERE espf.ID_FACILITATORE = :codiceFiscale"
			+ "		AND RUOLO_UTENTE = :ruolo"
			+ "		AND STATO_UTENTE <> 'TERMINATO'", nativeQuery = true)
	List<Long> findDistinctProgettiByIdFacilitatoreNonTerminato(@Param(value = "codiceFiscale")String codiceFiscale, 
			@Param(value = "ruolo")String ruolo);

	
	@Query(value = "SELECT * "
			+ "		FROM ente_sede_progetto_facilitatore espf "
			+ "		WHERE espf.ID_FACILITATORE = :codiceFiscale", nativeQuery = true)
	List<EnteSedeProgettoFacilitatoreEntity> findRuoloFacVolPerUtente(@Param(value = "codiceFiscale")String codiceFiscale);

	
	@Query(value = ""
			+ "     	SELECT DISTINCT espf.ID_PROGETTO as idProgetto, espf.ID_ENTE as idEnte"
			+ "			FROM ente_sede_progetto_facilitatore espf "
			+ "         INNER JOIN progetto p "
			+ "         ON p.id = espf.id_progetto "
			+ "         AND p.id_ente_gestore_progetto = espf.id_ente"
			+ "			WHERE espf.ID_FACILITATORE = :cfUtente    "
			+ "			AND RUOLO_UTENTE = :codiceRuolo           ", 
			nativeQuery = true)
	List<ProgettoEnteProjection> findIdProgettiFacilitatoreVolontarioPerGestore(
			@Param(value = "cfUtente")    String cfUtente,
			@Param(value = "codiceRuolo") String codiceRuolo);

	
	@Query(value = ""
			+ "     	SELECT DISTINCT espf.ID_PROGETTO as idProgetto, espf.ID_ENTE as idEnte"
			+ "			FROM ente_sede_progetto_facilitatore espf "
			+ "         INNER JOIN ente_partner ep "
			+ "         ON ep.id_progetto = espf.id_progetto "
			+ "         AND ep.id_ente = espf.id_ente"
			+ "			WHERE espf.ID_FACILITATORE = :cfUtente    "
			+ "			AND RUOLO_UTENTE = :codiceRuolo           ", 
			nativeQuery = true)
	List<ProgettoEnteProjection> findIdProgettiFacilitatoreVolontarioPerEntePartner(
			@Param(value = "cfUtente")    String cfUtente,
			@Param(value = "codiceRuolo") String codiceRuolo);

	
	@Query(value = "SELECT DISTINCT espf.STATO_UTENTE "
			+ "		FROM ente_sede_progetto_facilitatore espf "
			+ "		WHERE espf.ID_FACILITATORE = :cfUtente"
			+ "		AND RUOLO_UTENTE = :codiceRuolo "
			+ "     AND ID_PROGETTO = :idProgetto", 
			nativeQuery = true)
	List<String> findDistinctStatoByIdProgettoIdFacilitatoreVolontario(
			@Param(value = "cfUtente")String cfUtente,
			@Param(value = "codiceRuolo")String codiceRuolo,
			@Param(value = "idProgetto")Long idProgetto);

	
	@Query(value = "SELECT COUNT(*)"
			+ "		FROM ("
			+ "			SELECT DISTINCT espf.id_progetto, espf.id_ente "
			+ "			FROM ente_sede_progetto_facilitatore espf "
			+ "         INNER JOIN ente_partner ep "
			+ "         ON ep.id_progetto = espf.id_progetto "
			+ "         AND ep.id_ente = espf.id_ente"
			+ "			WHERE espf.ID_FACILITATORE = :cfUtente"
			+ "			AND RUOLO_UTENTE = :codiceRuolo "
			+ " "
			+ "         UNION"
			+ " "
			+ "     	SELECT DISTINCT espf.ID_PROGETTO, espf.ID_ENTE"
			+ "			FROM ente_sede_progetto_facilitatore espf "
			+ "         INNER JOIN progetto p "
			+ "         ON p.id = espf.id_progetto "
			+ "         AND p.id_ente_gestore_progetto = espf.id_ente"
			+ "			WHERE espf.ID_FACILITATORE = :cfUtente    "
			+ "			AND RUOLO_UTENTE = :codiceRuolo           "
			+ "     ) as result", 
			nativeQuery = true)
	Integer countByIdFacilitatore(
			@Param(value = "cfUtente")String cfUtente,
			@Param(value = "codiceRuolo")String codiceRuolo);

	@Query(value = "SELECT * "
			+ " FROM "
			+ " ente_sede_progetto_facilitatore "
			+ " WHERE 1=1 "
			+ " AND "
			+ " ID_PROGETTO != :idProgetto "
			+ " AND "
			+ " RUOLO_UTENTE = :codiceRuolo "
			+ " AND "
			+ " ID_FACILITATORE = :codiceFiscaleUtente",
			nativeQuery = true)
	List<EnteSedeProgettoFacilitatoreEntity> findAltreAssociazioni(@Param("idProgetto") Long idProgetto, @Param("codiceFiscaleUtente") String codiceFiscaleUtente, @Param("codiceRuolo") String codiceRuolo);

	@Query(value = " SELECT * FROM "
			 + "	ente_sede_progetto_facilitatore espf"
			 + " WHERE 1=1 "
			 + "	AND ID_ENTE = :idEnte"
			 + "	AND ID_SEDE = :idSede "
			 + "	AND ID_PROGETTO = :idProgetto "
	   , nativeQuery = true)
	List<EnteSedeProgettoFacilitatoreEntity> findAllFacilitatoriEVolontariBySedeAndEnteAndProgetto(
			@Param("idSede") Long idSede, 
			@Param("idEnte") Long idEnte, 
			@Param("idProgetto") Long idProgetto
		);

	
	@Query(value = " SELECT u.nome as nome, "
			+ "u.email as email, "
			+ "espf.RUOLO_UTENTE as codiceRuolo "
			+ "FROM "
			+ "	ente_sede_progetto_facilitatore espf "
			+ " INNER JOIN utente u "
			+ " ON u.CODICE_FISCALE = espf.id_facilitatore"
			+ " WHERE 1=1 "
			+ "	AND espf.ID_PROGETTO = :idProgetto "
			, nativeQuery = true)
	List<UtenteFacilitatoreProjection> findAllEmailFacilitatoriEVolontariByProgetto(
			@Param("idProgetto") Long idProgetto
		);

	@Query(value = " "
			+ "	SELECT "
			+ "		DISTINCT * "
			+ " FROM "
			+ "		ente_sede_progetto_facilitatore espf "
			+ " WHERE 1=1 "
			+ "		AND espf.ID_PROGETTO = :idProgetto   "
			+ "		AND espf.ID_ENTE = :idEnte           "
			+ "		AND espf.ID_FACILITATORE = :cfUtente "
			, nativeQuery = true)
	List<EnteSedeProgettoFacilitatoreEntity> findByIdEnteAndIdProgettoAndIdFacilitatore(
			@Param("idEnte")Long idEnte, 
			@Param("idProgetto")Long idProgetto, 
			@Param("cfUtente")String cfUtente
		);

	@Query(value = "SELECT DISTINCT "
			+ "			espf.id_sede "
			+ "		FROM "
			+ "			ente_sede_progetto_facilitatore espf "
			+ "		WHERE "
			+ "			espf.id_facilitatore = :codiceFiscaleUtente "
			+ "		AND "
			+ "			espf.id_progetto = :idProgetto "
			+ "		AND "
			+ "			espf.id_ente = :idEnte ", nativeQuery = true)
	List<String> findIdsSediFacilitatoreByCodFiscaleAndIdProgettoAndIdEnte(
			@Param("codiceFiscaleUtente") String codiceFiscaleUtenteLoggato,
			@Param("idProgetto") Long idProgetto,
			@Param("idEnte") Long idEnte);

	@Query(value = "SELECT CONCAT "
			+ "			(u.cognome, ' ', u.nome) "
			+ "		FROM "
			+ "			utente u "
			+ "		WHERE "
			+ "			u.codice_fiscale = :codiceFiscaleFacilitatore", nativeQuery = true)
	String findNomeCompletoFacilitatoreByCodiceFiscale(
			@Param("codiceFiscaleFacilitatore") String codiceFiscaleFacilitatore);

	@Query(value = ""
			+ " SELECT DISTINCT "
			+ "	 e.ID as id "
			+ "	,e.NOME as nome "
			+ "	,e.NOME_BREVE as nomeBreve "
			+ " FROM   "
			+ "	ente e "
			+ "	INNER JOIN ente_sede_progetto_facilitatore espf "
			+ "	ON espf.id_ente = e.ID "
			+ " WHERE 1=1 "
			+ " 	AND espf.id_facilitatore = :codiceFiscaleFacilitatore "
			+ " 	AND espf.id_progetto = :idProgetto ", nativeQuery = true)
	List<EnteProjection> findEntiByFacilitatoreAndIdProgetto(
			@Param("codiceFiscaleFacilitatore") String codiceFiscaleFacilitatore,
			@Param("idProgetto") Long idProgetto);

	@Query(value = ""
			+ " SELECT DISTINCT "
			+ "	 	s.ID as id "
			+ "	    ,s.NOME as nome "
			+ " FROM"
			+ "		sede s "
			+ "		INNER JOIN ente_sede_progetto_facilitatore espf "
			+ "		ON espf.id_sede = s.ID "
			+ " WHERE 1=1 "
			+ " 	AND espf.id_facilitatore = :codiceFiscaleFacilitatore "
			+ " 	AND espf.id_ente = :idEnte "
			+ " 	AND espf.id_progetto = :idProgetto "
			+ "     AND espf.stato_utente <> 'TERMINATO' ", nativeQuery = true)
	List<SedeProjection> findSediByFacilitatore(
			@Param("codiceFiscaleFacilitatore") String codiceFiscaleFacilitatore,
			@Param("idEnte") Long idEnte,
			@Param("idProgetto") Long idProgetto);

	@Query(value = ""
			+ " SELECT * "
			+ " FROM ente_sede_progetto_facilitatore espf "
			+ " WHERE 1=1 "
			+ " 	AND espf.id_facilitatore = :cfUtenteLoggato "
			+ " 	AND espf.id_ente = :idEnteServizio "
			+ " 	AND espf.id_progetto = :idProgetto "
			+ "     AND espf.id_sede = :idSedeServizio ", nativeQuery = true)
	EnteSedeProgettoFacilitatoreEntity existsByChiave(
			@Param("cfUtenteLoggato") String cfUtenteLoggato,
			@Param("idEnteServizio") Long idEnteServizio,
			@Param("idProgetto") Long idProgetto,
			@Param("idSedeServizio") Long idSedeServizio);
}
