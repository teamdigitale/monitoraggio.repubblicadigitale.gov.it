package it.pa.repdgt.shared.repository;

import it.pa.repdgt.shared.entity.ReferentiDelegatiEnteGestoreProgettoEntity;
import it.pa.repdgt.shared.entity.key.ReferentiDelegatiEnteGestoreProgettoKey;
import it.pa.repdgt.shared.projection.ReferenteDelegatoEnteGestoreProgettoProjection;
import it.pa.repdgt.shared.projection.UtenteProjection;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ReferentiDelegatiEnteGestoreProgettoRepository extends JpaRepository<ReferentiDelegatiEnteGestoreProgettoEntity, ReferentiDelegatiEnteGestoreProgettoKey> {

	
	@Query(value = " "
			+ " SELECT "
			 + "	 u.ID "
			 + "	,u.NOME "
			 + "	,u.COGNOME "
			 + "	,u.CODICE_FISCALE as codiceFiscale "
			 + "	,rdgp.STATO_UTENTE as STATO "
			 + "	,case when :codiceRuolo in ('REPP', 'DEPP','FAC','VOL') then 'false' else 'true' end as associatoAUtente"
			 + " FROM "
			 + "	referente_delegati_gestore_progetto rdgp"
			 + "    INNER JOIN utente u"
			 + "	ON u.CODICE_FISCALE = rdgp.CF_UTENTE"
			 + " WHERE 1=1 "
			 + "	AND ID_PROGETTO = :idProgetto "
			 + "	AND ID_ENTE = :idEnte "
			 + "	AND CODICE_RUOLO = 'REGP'", 
	   nativeQuery = true)
	List<UtenteProjection> findNomeStatoReferentiEnteGestoreByIdProgettoAndIdEnte(
			@Param(value = "codiceRuolo") String codiceRuolo,
			@Param(value = "idProgetto") Long idProgetto,
			@Param(value = "idEnte") Long idEnte);

	@Query(value = " "
			+ " SELECT "
			 + "	 u.ID "
			 + "	,u.NOME "
			 + "	,u.COGNOME "
			 + "	,u.CODICE_FISCALE as codiceFiscale "
			 + "	,rdgp.STATO_UTENTE as STATO "
			 + "	,case when :codiceRuolo in ('REPP', 'DEPP','FAC','VOL') then 'false' else 'true' end as associatoAUtente"
			 + " FROM "
			 + "	referente_delegati_gestore_progetto rdgp"
			 + "    INNER JOIN utente u"
			 + "	ON u.CODICE_FISCALE = rdgp.CF_UTENTE"
			 + " WHERE 1=1 " 
			 + "	AND ID_PROGETTO = :idProgetto "
			 + "	AND ID_ENTE = :idEnte "
			 + "	AND CODICE_RUOLO = 'DEGP'", 
	   nativeQuery = true)
	List<UtenteProjection> findNomeStatoDelegatiEnteGestoreByIdProgettoAndIdEnte(
			@Param(value = "codiceRuolo") String codiceRuolo,
			@Param(value = "idProgetto") Long idProgetto,
			@Param(value = "idEnte") Long idEnte);

	@Query(value = " "
			+ " SELECT * "
			+ " FROM "
			+ " referente_delegati_gestore_progetto "
			+ " WHERE 1=1 "
			+ " AND "
			+ " ID_PROGETTO = :idProgetto "
			+ " AND "
			+ " CODICE_RUOLO = :codiceRuolo "
			+ " AND "
			+ " CF_UTENTE != :codiceFiscaleUtente "
			+ "	AND "
			+ "	ID_ENTE = :idEnte "
			+ "	AND "
			+ "	STATO_UTENTE = 'ATTIVO'",
			nativeQuery = true)
	List<ReferentiDelegatiEnteGestoreProgettoEntity> findAltriReferentiODelegatiAttivi(
			@Param(value = "idProgetto") Long idProgetto, 
			@Param(value = "codiceFiscaleUtente") String codiceFiscaleUtente, 
			@Param(value = "idEnte") Long idEnte, 
			@Param(value = "codiceRuolo") String codiceRuolo);

	@Query(value = " "
			+ " SELECT * "
			+ " FROM "
			+ " referente_delegati_gestore_progetto "
			+ " WHERE 1=1 "
			+ " AND "
			+ " ID_PROGETTO != :idProgetto "
			+ " AND "
			+ " CODICE_RUOLO = :codiceRuolo "
			+ " AND "
			+ " CF_UTENTE = :codiceFiscaleUtente",
			nativeQuery = true)
	List<ReferentiDelegatiEnteGestoreProgettoEntity> findAltreAssociazioni(
			@Param(value = "idProgetto") Long idProgetto, 
			@Param(value = "codiceFiscaleUtente") String codiceFiscaleUtente, 
			@Param(value = "codiceRuolo") String codiceRuolo);

	@Query(value = "SELECT * "
			+ "FROM referente_delegati_gestore_progetto rdgp "
			+ "WHERE rdgp.ID_PROGETTO = :idProgetto "
			+ "AND rdgp.ID_ENTE = :idEnte", 
			nativeQuery = true)
	List<ReferentiDelegatiEnteGestoreProgettoEntity> findReferentieDelegatiPerProgettoAndIdEnte(@Param(value = "idProgetto") Long idProgetto,
			@Param(value = "idEnte") Long idEnte);

	@Query(value = ""
			+ " SELECT      "
			+ "		ut.email "
			+ " FROM        "
			+ "		referente_delegati_gestore_progetto rdgp   "
			+ " 	INNER JOIN utente ut "
			+ "		ON ut.codice_fiscale = rdgp.cf_utente      "
			+ " WHERE rdgp.ID_PROGETTO = :idProgetto           ", 
			nativeQuery = true)
	List<String> findEmailReferentieDelegatiPerProgetto(@Param("idProgetto") Long idProgetto);

	
	@Query(value = "SELECT COUNT(*) "
			+ "FROM referente_delegati_gestore_progetto rdgp "
			+ "WHERE rdgp.CF_UTENTE = :codiceFiscaleUtente "
			+ "		AND rdgp.CODICE_RUOLO = :codiceRuolo ", 
			nativeQuery = true)
	int countAssociazioniReferenteDelegato(
			@Param(value = "codiceFiscaleUtente") String codiceFiscaleUtente, 
			@Param(value = "codiceRuolo") String codiceRuolo);

	@Query(value = "SELECT * "
			+ "FROM referente_delegati_gestore_progetto rdgp "
			+ "WHERE rdgp.ID_PROGETTO = :idProgetto "
			+ "		AND rdgp.CF_UTENTE = :codiceFiscaleUtente "
			+ "		AND rdgp.ID_ENTE = :idEnte"
			+ "		AND rdgp.CODICE_RUOLO = :codiceRuolo", 
			nativeQuery = true)
	Optional<ReferentiDelegatiEnteGestoreProgettoEntity> findReferenteDelegatiEnteGestoreProgetto(
			@Param(value = "idProgetto") Long idProgetto,
			@Param(value = "codiceFiscaleUtente") String codiceFiscaleUtente,
			@Param(value = "idEnte") Long idEnte,
			@Param(value = "codiceRuolo") String codiceRuolo);

	@Query(value = "SELECT * "
			+ "FROM referente_delegati_gestore_progetto rdgp "
			+ "WHERE rdgp.ID_PROGETTO = :idProgetto "
			+ "AND   rdgp.ID_ENTE = :idEnte", 
			nativeQuery = true)
	List<ReferentiDelegatiEnteGestoreProgettoEntity> findReferentiAndDelegatiByIdProgettoAndIdEnte(
			@Param(value = "idProgetto") Long idProgetto,
			@Param(value = "idEnte") Long idEnte);

	
	@Query(value = " "
			+ " SELECT         				       "
			+ "		u.email as email,"
			+ "     u.nome as nome,"
			+ "     rdgp.CODICE_RUOLO as codiceRuolo              "
			+ "		rdgp.id_progetto as idProgetto "
			+ "  FROM                              "
			+ "		referente_delegati_gestore_progetto rdgp "
			+ "     INNER JOIN utente u                      "
			+ "		ON u.CODICE_FISCALE = rdgp.CF_UTENTE     "
			+ " WHERE 1=1 "
			+ "		AND rdgp.ID_PROGETTO IN ( :idsProgetto ) ", 
			nativeQuery = true)
	List<ReferenteDelegatoEnteGestoreProgettoProjection> findEmailReferentiDelegatiEnteGestoreByIdsProgetti(
			@Param(value = "idsProgetto") List<Long> idsProgetto
		);

	
	@Query(value = "SELECT stato_utente "
			+ "FROM referente_delegati_gestore_progetto rdg "
			+ "WHERE rdg.CF_UTENTE = :cfUtente "
			+ "AND rdg.id_progetto = :idProgetto "
			+ "AND rdg.codice_ruolo = :codiceRuolo", 
			nativeQuery = true)
	public List<String> findStatoByCfUtente(
			@Param("cfUtente") String cfUtente, 
			@Param("idProgetto") Long idProgetto, 
			@Param("codiceRuolo") String codiceRuolo);

	
	@Query(value = "select count(*) "
			+ "FROM referente_delegati_gestore_progetto rdg "
			+ "INNER JOIN progetto p "
			+ "ON rdg.id_progetto = p.id "
			+ "AND rdg.id_ente = p.id_ente_gestore_progetto "
			+ "WHERE rdg.CF_UTENTE = :cfUtente "
			+ "AND rdg.codice_ruolo = :codiceRuolo", 
			nativeQuery = true)
	public Integer countByCfUtenteAndCodiceRuolo(
			@Param("cfUtente") String cfUtente, 
			@Param("codiceRuolo") String codiceRuolo);

	
	@Query(value = "select * "
			+ "FROM referente_delegati_gestore_progetto rdg "
			+ "WHERE rdg.CF_UTENTE = :cfUtente ", 
			nativeQuery = true)
	public List<ReferentiDelegatiEnteGestoreProgettoEntity> findByCodFiscaleUtente(@Param("cfUtente") String cfUtente);

	
	@Query(value = ""
			 + " SELECT * "
			 + " FROM "
			 + "	referente_delegati_gestore_progetto "
			 + " WHERE 1=1"
			 + "	AND ID_PROGETTO = :idProgetto",
	   nativeQuery = true)
	List<ReferentiDelegatiEnteGestoreProgettoEntity> getReferentiDelegatiEnteGestoreProgettoByIdProgetto(@Param(value = "idProgetto") Long idProgetto);

	@Query(value = "SELECT * "
			+ "FROM referente_delegati_gestore_progetto rdgp "
			+ "WHERE rdgp.ID_PROGETTO = :idProgetto "
			+ "		AND rdgp.STATO_UTENTE != 'TERMINATO' ", 
			nativeQuery = true)
	List<ReferentiDelegatiEnteGestoreProgettoEntity> findReferentiEDelegatiProgetto(@Param(value = "idProgetto") Long idProgetto);
}
