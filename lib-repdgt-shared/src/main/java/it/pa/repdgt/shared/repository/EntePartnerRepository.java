package it.pa.repdgt.shared.repository;

import it.pa.repdgt.shared.entity.EntePartnerEntity;
import it.pa.repdgt.shared.entity.key.EntePartnerKey;
import it.pa.repdgt.shared.projection.EnteProjection;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface EntePartnerRepository extends JpaRepository<EntePartnerEntity, EntePartnerKey> {

 
	
	@Query(value = "SELECT * FROM ente_partner WHERE id_progetto = :idProgetto", nativeQuery = true)
	public List<EntePartnerEntity> findEntiPartnerByProgetto(
			@Param(value = "idProgetto") Long idProgetto);

	
	@Query(value = " SELECT "
			 + " 	 ente.ID as id "
			 + "	,ente.NOME as nome "
			 + "	,ente.NOME_BREVE as nomeBreve "
			 + "	,ente.PARTITA_IVA as partitaIva"
			 + "	,ente.TIPOLOGIA as tipologia "
			 + "	,ente.SEDE_LEGALE as sedeLegale "
			 + "	,ente.INDIRIZZO_PEC as indirizzoPec "
			 + "	,ep.STATO_ENTE_PARTNER as statoEnte "
			 + "	,'Ente Partner' as profilo "
			 + " FROM "
			 + "	ente ente "
			 + "	INNER JOIN ente_partner ep "
			 + "	ON ep.ID_ENTE = ente.ID"
			 + " WHERE "
			 + " ep.ID_PROGETTO = :idProgetto"
			 + " AND "
			 + " ep.ID_ENTE = :idEnte", 
	  nativeQuery = true)
	public EnteProjection findEntePartnerByIdProgettoAndIdEnte(
			@Param("idProgetto") Long idProgetto,
			@Param("idEnte") Long idEnte);

	@Query(value = "SELECT * "
			+ "FROM ente_partner ep "
			+ "WHERE ep.ID_ENTE = :idEnte "
			+ "		AND ep.ID_PROGETTO = :idProgetto ", 
			nativeQuery = true)
	public EntePartnerEntity findEntePartnerByIdEnteAndIdProgetto(
			@Param("idEnte") Long idEnte,
			@Param("idProgetto") Long idProgetto);

	@Query(value = "SELECT ep.* "
			+ "FROM referente_delegati_partner rdp "
			+ "INNER JOIN ente_partner ep "
			+ " ON rdp.id_ente = ep.id_ente "
			+ " AND rdp.id_progetto = ep.id_progetto "
			+ "WHERE rdp.CF_UTENTE = :cfUtente "
			+ "		AND rdp.CODICE_RUOLO = :ruolo ", 
			nativeQuery = true)
	public List<EntePartnerEntity> findIdProgettiEntePartnerByRuoloUtente(
			@Param(value = "cfUtente") String cfUtente,
			@Param(value = "ruolo") String ruolo
	);

	@Query(value = "SELECT ID_ENTE "
			+ "FROM ente_partner ep "
			+ "INNER JOIN progetto p "
			+ "ON ep.ID_PROGETTO = p.ID "
			+ "WHERE "
			+ "   p.ID = :idProgetto", nativeQuery = true)
	public List<Long> findIdEntiPartnerByProgetto(
			@Param(value = "idProgetto") Long idProgetto);

	@Query(value = "SELECT CONCAT(utente.COGNOME,' ', utente.NOME) "
			+ "FROM utente utente "
			+ "	INNER JOIN referente_delegati_partner  rdp "
			+ "		ON utente.CODICE_FISCALE = rdp.CF_UTENTE "
			+ "WHERE rdp.ID_PROGETTO = :idProgetto "
			+ "		AND rdp.CODICE_RUOLO = 'REPP' "
			+ "		AND rdp.ID_ENTE = :idEnte ", 
			nativeQuery = true)
	public List<String> findReferentiEntePartnerProgetto(
			@Param(value = "idProgetto") Long idProgetto, 
			@Param(value = "idEnte") Long idEnte
	);

	
	@Query(value = "SELECT utente.codice_fiscale "
			+ "FROM utente utente "
			+ "	INNER JOIN referente_delegati_partner  rdp "
			+ "		ON utente.CODICE_FISCALE = rdp.CF_UTENTE "
			+ "WHERE rdp.ID_PROGETTO = :idProgetto "
			+ "		AND rdp.CODICE_RUOLO = :codiceRuolo "
			+ "		AND rdp.ID_ENTE = :idEnte ", 
			nativeQuery = true)
	public List<String> findCodiceFiscaleReferentiODelegatiEntePartnerProgetto(
			@Param(value = "idProgetto") Long idProgetto, 
			@Param(value = "idEnte") Long idEnte,
			@Param(value = "codiceRuolo") String codiceRuolo
	);

	@Query(value = "SELECT ep.STATO_ENTE_PARTNER "
			+ "FROM ente_partner ep "
			+ "WHERE ep.ID_PROGETTO = :idProgetto "
			+ "		AND ep.ID_ENTE = :idEnte ", 
			nativeQuery = true)
	public String findStatoEntePartner(
			@Param(value = "idProgetto") Long idProgetto, 
			@Param(value = "idEnte") Long idEnte
	);

	@Modifying
	@Query(value = "DELETE "
			+ "FROM ente_partner ep "
			+ "WHERE ep.ID_PROGETTO = :idProgetto ",
			nativeQuery = true)
	void cancellaEntiPartner(@Param("idProgetto") Long idProgetto);
}
