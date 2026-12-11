package it.pa.repdgt.shared.repository;

import it.pa.repdgt.shared.entity.ReferentiDelegatiEnteGestoreProgrammaEntity;
import it.pa.repdgt.shared.entity.key.ReferentiDelegatiEnteGestoreProgrammaKey;
import it.pa.repdgt.shared.projection.UtenteProjection;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ReferentiDelegatiEnteGestoreProgrammaRepository extends JpaRepository<ReferentiDelegatiEnteGestoreProgrammaEntity, ReferentiDelegatiEnteGestoreProgrammaKey> {

	@Query(value = " "
			+ " SELECT "
			 + "	 u.ID "
			 + "	,u.NOME "
			 + "	,u.COGNOME "
			 + "	,u.CODICE_FISCALE as codiceFiscale"
			 + "	,rdgp.STATO_UTENTE as STATO "
			 + "	,case when :codiceRuolo in ('REGP', 'DEGP', 'REPP', 'DEPP','FAC','VOL') then 'false' else 'true' end as associatoAUtente"
			 + " FROM "
			 + "	referente_delegati_gestore_programma rdgp"
			 + "    INNER JOIN utente u"
			 + "	ON u.CODICE_FISCALE = rdgp.CF_UTENTE"
			 + " WHERE 1=1 "
			 + "	AND ID_PROGRAMMA = :idProgramma "
			 + "	AND ID_ENTE = :idEnte "
			 + "	AND CODICE_RUOLO = 'REG'", 
	   nativeQuery = true)
	List<UtenteProjection> findNomeStatoReferentiEnteGestoreByIdProgrammaAndIdEnte(
			@Param(value = "codiceRuolo") String codiceRuolo,
			@Param(value = "idProgramma") Long idProgramma,
			@Param(value = "idEnte") Long idEnte);

	@Query(value = " "
			+ " SELECT "
			 + "	 u.ID "
			 + "	,u.NOME "
			 + "	,u.COGNOME "
			 + "	,u.CODICE_FISCALE as codiceFiscale"
			 + "	,rdgp.STATO_UTENTE as STATO "
			 + "	,case when :codiceRuolo in ('REGP', 'DEGP', 'REPP', 'DEPP','FAC','VOL') then 'false' else 'true' end as associatoAUtente "
			 + " FROM "
			 + "	referente_delegati_gestore_programma rdgp"
			 + "    INNER JOIN utente u"
			 + "	ON u.CODICE_FISCALE = rdgp.CF_UTENTE"
			 + " WHERE 1=1 " 
			 + "	AND ID_PROGRAMMA = :idProgramma "
			 + "    AND ID_ENTE = :idEnte "
			 + "	AND CODICE_RUOLO = 'DEG'", 
	   nativeQuery = true)
	List<UtenteProjection> findNomeStatoDelegatiEnteGestoreByIdProgrammaAndIdEnte(
			@Param(value = "codiceRuolo") String codiceRuolo,
			@Param(value = "idProgramma") Long idProgramma,
			@Param(value = "idEnte") Long idEnte);

	@Query(value = " "
			+ " SELECT * "
			+ " FROM "
			+ " referente_delegati_gestore_programma "
			+ " WHERE 1=1 "
			+ " AND "
			+ " ID_PROGRAMMA = :idProgramma "
			+ " AND "
			+ " CODICE_RUOLO = :codiceRuolo "
			+ " AND "
			+ " CF_UTENTE != :codiceFiscaleUtente "
			+ "	AND "
			+ "	ID_ENTE = :idEnte "
			+ " AND "
			+ " STATO_UTENTE = 'ATTIVO'",
			nativeQuery = true)
	List<ReferentiDelegatiEnteGestoreProgrammaEntity> findAltriReferentiODelegatiAttivi(
			@Param(value = "idProgramma") Long idProgramma,
			@Param(value = "codiceFiscaleUtente") String codiceFiscaleUtente, 
			@Param(value = "idEnte") Long idEnte,
			@Param(value = "codiceRuolo") String codiceRuolo);

	@Query(value = " "
			+ " SELECT * "
			+ " FROM "
			+ " referente_delegati_gestore_programma "
			+ " WHERE 1=1 "
			+ " AND "
			+ " ID_PROGRAMMA != :idProgramma "
			+ " AND "
			+ " CODICE_RUOLO = :codiceRuolo "
			+ " AND "
			+ " CF_UTENTE = :codiceFiscaleUtente",
			nativeQuery = true)
	List<ReferentiDelegatiEnteGestoreProgrammaEntity> findAltreAssociazioni(
			@Param(value = "idProgramma") Long idProgramma,
			@Param(value = "codiceFiscaleUtente") String codiceFiscaleUtente, 
			@Param(value = "codiceRuolo") String codiceRuolo);

	@Query(value = "SELECT * "
			+ "FROM referente_delegati_gestore_programma rdg "
			+ "WHERE rdg.ID_PROGRAMMA = :idProgramma "
			+ "AND   rdg.ID_ENTE = :idEnte", 
			nativeQuery = true)
	List<ReferentiDelegatiEnteGestoreProgrammaEntity> findReferentiAndDelegatiByIdProgrammaAndIdEnte(
			@Param(value = "idProgramma") Long idProgramma,
			@Param(value = "idEnte") Long idEnte);

	@Query(value = "SELECT COUNT(*) "
			+ "FROM referente_delegati_gestore_programma rdg "
			+ "WHERE rdg.CF_UTENTE = :codFiscaleUtente"
			+ "		AND rdg.CODICE_RUOLO = :codiceRuolo ", 
			nativeQuery = true)
	int countAssociazioniReferenteDelegato(
			@Param(value = "codFiscaleUtente") String codFiscaleUtente, 
			@Param(value = "codiceRuolo") String codiceRuolo);

	@Query(value = "SELECT * "
			+ "FROM referente_delegati_gestore_programma rdg "
			+ "WHERE rdg.ID_PROGRAMMA = :idProgramma "
			+ "		AND rdg.ID_ENTE = :idEnte "
			+ "		AND rdg.CF_UTENTE = :codiceFiscaleUtente"
			+ "		AND rdg.CODICE_RUOLO = :codiceRuolo", 
			nativeQuery = true)
	Optional<ReferentiDelegatiEnteGestoreProgrammaEntity> findReferenteDelegatiEnteGestoreProgramma(
			@Param(value = "idProgramma") Long idProgramma,
			@Param(value = "codiceFiscaleUtente") String codiceFiscaleUtente, 
			@Param(value = "idEnte") Long idEnte,
			@Param(value = "codiceRuolo") String codiceRuolo);

	
	@Query(value = "SELECT stato_utente "
			+ "FROM referente_delegati_gestore_programma rdg "
			+ "INNER JOIN programma p "
			+ "ON rdg.id_programma = p.id "
			+ "AND rdg.id_ente = p.id_ente_gestore_programma "
			+ "WHERE rdg.CF_UTENTE = :cfUtente "
			+ "AND rdg.id_programma = :idProgramma "
			+ "AND rdg.codice_ruolo = :codiceRuolo", 
			nativeQuery = true)
	public List<String> findStatoByCfUtente(
			@Param("cfUtente") String cfUtente, 
			@Param("idProgramma") Long idProgramma, 
			@Param("codiceRuolo") String codiceRuolo);

	
	@Query(value = "select count(*) "
			+ "FROM referente_delegati_gestore_programma rdg "
			+ "INNER JOIN programma p "
			+ "ON rdg.id_programma = p.id "
			+ "AND rdg.id_ente = p.id_ente_gestore_programma "
			+ "WHERE rdg.CF_UTENTE = :cfUtente "
			+ "AND rdg.codice_ruolo = :codiceRuolo", 
			nativeQuery = true)
	public Integer countByCfUtenteAndCodiceRuolo(
			@Param("cfUtente") String cfUtente, 
			@Param("codiceRuolo") String codiceRuolo);

	
	@Query(value = "select * "
			+ "FROM referente_delegati_gestore_programma rdg "
			+ "WHERE rdg.CF_UTENTE = :cfUtente ", 
			nativeQuery = true)
	public List<ReferentiDelegatiEnteGestoreProgrammaEntity> findByCodFiscaleUtente(@Param("cfUtente") String cfUtente);

	
	@Query(value = ""
			 + " SELECT * "
			 + " FROM "
			 + "	referente_delegati_gestore_programma "
			 + " WHERE 1=1"
			 + "	AND ID_PROGRAMMA = :idProgramma",
	   nativeQuery = true)
	List<ReferentiDelegatiEnteGestoreProgrammaEntity> getReferentiDelegatiEnteGestoreProgrammaByIdProgramma(@Param(value = "idProgramma") Long idProgramma);

	@Query(value ="SELECT * "
			+ "FROM referente_delegati_gestore_programma rdg "
			+ "WHERE rdg.ID_PROGRAMMA = :idProgramma "
			+ "		AND rdg.STATO_UTENTE != 'TERMINATO' ", 
			nativeQuery = true)
	List<ReferentiDelegatiEnteGestoreProgrammaEntity> findReferentiEDelegatiProgramma(@Param(value = "idProgramma") Long idProgramma);
}
