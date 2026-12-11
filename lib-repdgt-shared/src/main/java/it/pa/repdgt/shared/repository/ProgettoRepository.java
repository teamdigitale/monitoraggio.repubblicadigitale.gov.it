package it.pa.repdgt.shared.repository;

import it.pa.repdgt.shared.entity.ProgettoEntity;
import it.pa.repdgt.shared.entity.light.ProgettoLightEntity;
import it.pa.repdgt.shared.projection.ProgettoProjection;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProgettoRepository extends JpaRepository<ProgettoEntity, Long> {

	
	@Query(value = "SELECT p "
				 + "FROM ProgettoLightEntity p "
				 + "WHERE p.id = :theId")
	public Optional<ProgettoLightEntity> findProgettoLightById(@Param(value="theId") Long id);

	
	
	@Query(value = "SELECT *"
				+ " FROM "
				+ "		progetto progetto"
				+ " INNER JOIN programma programma "
				+ "		ON programma.ID = progetto.ID_PROGRAMMA"
				+ " WHERE 	1=1"
				+ " 	AND	 ( :nomeProgetto IS NULL  			OR   progetto.NOME LIKE %:nomeProgetto% )"
				+ " 	AND  ( COALESCE(:policies) IS NULL  	OR  programma.POLICY IN (:policies) )"
				+ " 	AND  ( COALESCE(:stati) IS NULL  		OR  programma.STATO IN (:stati) )"
				+ " 	AND  ( COALESCE(:idsProgrammi) IS NULL  OR  progetto.ID_PROGRAMMA IN (:idsProgrammi) )", 
			nativeQuery = true)
	public List<ProgettoEntity> findByFilter(
			@Param(value = "nomeProgetto") String nomeProgetto, 
			@Param(value = "policies") List<String> policy,
			@Param(value = "stati")  List<String> stati,
			@Param(value = "idsProgrammi") List<String> idsProgrammi
		);

	
	@Query(value = "SELECT * "
				 + "FROM progetto p "
				 + "WHERE p.STATO != 'NON ATTIVO'", 
		   nativeQuery = true)
	public List<ProgettoEntity> findAll();

	@Query(value = "SELECT progetto.ID "
			+ "FROM progetto progetto "
			+ "WHERE progetto.ID_ENTE_GESTORE_PROGETTO = :idEnte ", 
			nativeQuery = true)
	public List<Long> findIdProgettiByIdEnte(@Param(value ="idEnte") Long idEnte);

	@Query(value = "SELECT utente.NOME, utente.COGNOME "
			+ "FROM UTENTE utente "
			+ "	INNER JOIN referente_delegati_gestore_progetto rdgp "
			+ "		ON utente.CODICE_FISCALE = rdgp.CF_UTENTE "
			+ "	INNER JOIN PROGETTO progetto "
			+ "		ON rdgp.ID_PROGETTO = progetto.ID "
			+ "WHERE progetto.ID = :idProgetto "
			+ "		AND rdgp.CODICE_RUOLO = 'REGP'",
			nativeQuery = true)
	public List<String> findReferentiProgettoById(@Param(value = "idProgetto") Long id);

	

	@Query(value = "SELECT progetto.ID "
			+ "FROM ente_partner ep "
			+ "	INNER JOIN progetto progetto "
			+ "		ON ep.ID_PROGETTO = progetto.ID "
			+ "WHERE ep.ID_ENTE = :idEnte ",
			nativeQuery = true)
	public List<Long> findIdProgettiEntePartnerByIdEnte(@Param(value = "idEnte") Long idEnte);

	@Query(value = "SELECT COUNT(*) "
			+ "FROM progetto progetto "
			+ "WHERE progetto.ID_ENTE_GESTORE_PROGETTO = :idEnte", 
			nativeQuery = true)
	public int countProgettiEnte(@Param(value = "idEnte") Long idEnte);

	@Query(value = "SELECT COUNT(*) "
			+ "FROM ente_partner ep "
			+ "WHERE ep.ID_ENTE = :idEnte", 
			nativeQuery = true)
	public int countProgettiEntePartner(@Param(value = "idEnte") Long idEnte);

	@Query(value = "SELECT * "
			+ "FROM progetto progetto "
			+ "WHERE progetto.ID_ENTE_GESTORE_PROGETTO = :idEnte ",
			nativeQuery = true)
	public List<ProgettoEntity> getProgettiByIdEnte(@Param(value = "idEnte") Long idEnte);

	@Query(value = "SELECT distinct rdgp.ID_PROGETTO "
			+ "FROM referente_delegati_gestore_progetto rdgp "
			+ "INNER JOIN progetto p "
			+ "ON rdgp.id_progetto = p.id "
			+ "AND rdgp.id_ente = p.id_ente_gestore_progetto "
			+ "WHERE rdgp.CF_UTENTE = :cfUtente "
			+ "		AND rdgp.CODICE_RUOLO = :ruolo ",
			nativeQuery = true)
	public List<Long> findDistinctIdProgettiByRuoloUtente(
			@Param(value = "cfUtente") String cfUtente,
			@Param(value = "ruolo") String ruolo
	);

	
	@Query(value = " "
				 + " SELECT "
				 + "	p.* "
				 + " FROM   "
				 + "	progetto p "
				 + " WHERE 1=1     "
				 + "	AND p.STATO = :statoProgetto "
				 + " ",
		   nativeQuery = true)
	List<ProgettoEntity> findProgettiByStato(@Param(value = "statoProgetto") String statoProgetto);

	@Query(value = "SELECT * FROM progetto p WHERE p.ID_PROGRAMMA = :idProgramma", nativeQuery = true)
	public List<ProgettoEntity> findProgettiByIdProgramma(@Param(value="idProgramma") Long idProgramma);

	@Query(value = "SELECT progetto.*"
			+ " FROM progetto progetto "
			+ "	INNER JOIN programma programma "
			+ "		ON progetto.ID_PROGRAMMA = programma.ID "
			+ "	LEFT JOIN ente ente "
			+ "		ON progetto.ID_ENTE_GESTORE_PROGETTO = ente.ID "
			+ " WHERE  1=1"
		    + " 	AND	 ( :criterioRicerca IS NULL  "
			+ "			OR CONVERT(progetto.ID, CHAR) = :criterioRicerca "
			+ "			OR UPPER( progetto.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
		    + "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND  ( COALESCE(:policies) IS NULL 	OR   programma.POLICY IN (:policies) )"
			+ " 	AND	 ( COALESCE(:idsProgrammi) IS NULL  OR   programma.ID IN (:idsProgrammi) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR progetto.STATO IN (:stati) )",
		  nativeQuery = true)
	public List<ProgettoEntity> findAll(
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "criterioRicercaLike") String criterioRicercaLike, 
			@Param(value = "policies") List<String> policies,
			@Param(value = "idsProgrammi") List<String> idsProgrammi, 
			@Param(value = "stati") List<String> stati);

	
	@Query(value = "SELECT count(*)"
			+ " FROM progetto progetto "
			+ "	INNER JOIN programma programma "
			+ "		ON progetto.ID_PROGRAMMA = programma.ID "
			+ "	LEFT JOIN ente ente "
			+ "		ON progetto.ID_ENTE_GESTORE_PROGETTO = ente.ID "
			+ " WHERE  1=1"
			+ " 	AND	 ( :criterioRicerca IS NULL  "
			+ "			OR CONVERT(progetto.ID, CHAR) = :criterioRicerca "
			+ "			OR UPPER( progetto.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
			+ "			OR UPPER( progetto.NOME ) LIKE UPPER( :criterioRicercaLike ) "
			+ "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND  ( COALESCE(:policies) IS NULL 	OR   programma.POLICY IN (:policies) )"
			+ " 	AND	 ( COALESCE(:idsProgrammi) IS NULL  OR   programma.ID IN (:idsProgrammi) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR progetto.STATO IN (:stati) )",
			nativeQuery = true)
	public Long countAll(
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "criterioRicercaLike") String criterioRicercaLike, 
			@Param(value = "policies") List<String> policies,
			@Param(value = "idsProgrammi") List<String> idsProgrammi, 
			@Param(value = "stati") List<String> stati);

	
	@Query(value = "SELECT progetto.*"
			+ " FROM progetto progetto "
			+ "	INNER JOIN programma programma "
			+ "		ON progetto.ID_PROGRAMMA = programma.ID "
			+ "	LEFT JOIN ente ente "
			+ "		ON progetto.ID_ENTE_GESTORE_PROGETTO = ente.ID "
			+ " WHERE  1=1"
			+ " 	AND	 ( :criterioRicerca IS NULL  "
			+ "			OR CONVERT(progetto.ID, CHAR) = :criterioRicerca "
			+ "			OR UPPER( progetto.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
			+ "			OR UPPER( progetto.NOME ) LIKE UPPER( :criterioRicercaLike ) "
			+ "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND  ( COALESCE(:policies) IS NULL 	OR   programma.POLICY IN (:policies) )"
			+ " 	AND	 ( COALESCE(:idsProgrammi) IS NULL  OR   programma.ID IN (:idsProgrammi) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR progetto.STATO IN (:stati) )"
			+ "	 ORDER BY progetto.nome_breve "
			+ "  LIMIT :currPageIndex, :pageSize",
			nativeQuery = true)
	public List<ProgettoEntity> findAllPaginati(
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "criterioRicercaLike") String criterioRicercaLike, 
			@Param(value = "policies") List<String> policies,
			@Param(value = "idsProgrammi") List<String> idsProgrammi, 
			@Param(value = "stati") List<String> stati,
			@Param(value = "currPageIndex") Integer currPageIndex, 
			@Param(value = "pageSize") Integer pageSize);

	@Query(value = "SELECT *"
			+ " FROM "
			+ "		progetto progetto "
			+ "	INNER JOIN programma programma "
			+ "		ON progetto.ID_PROGRAMMA = programma.ID "
			+ "	LEFT JOIN ente ente "
			+ "		ON progetto.ID_ENTE_GESTORE_PROGETTO = ente.ID "
			+ " WHERE 	1=1"
			+ "		AND programma.POLICY = :policy "
		    + " 	AND	 ( :criterioRicerca IS NULL  "
			+ "			OR CONVERT(progetto.ID, CHAR) = :criterioRicerca "
			+ "			OR UPPER( progetto.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
			+ "			OR UPPER( progetto.NOME ) LIKE UPPER( :criterioRicercaLike ) "
		    + "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND	 ( COALESCE(:idsProgrammi) IS NULL  OR   programma.ID IN (:idsProgrammi) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR progetto.STATO IN (:stati) )"
			+ "	 ORDER BY progetto.nome_breve "
			+ "  LIMIT :currPageIndex, :pageSize",
		   nativeQuery = true)
	public List<ProgettoEntity> findByPolicyPaginati(
				@Param("policy") String policy,
				@Param(value = "criterioRicerca") String criterioRicerca,
				@Param(value = "criterioRicercaLike") String criterioRicercaLike, 
				@Param(value = "idsProgrammi") List<String> idsProgrammi, 
				@Param(value = "stati") List<String> stati,
				@Param(value = "currPageIndex") Integer currPageIndex, 
				@Param(value = "pageSize") Integer pageSize
			);

	
	@Query(value = "SELECT *"
			+ " FROM "
			+ "		progetto progetto "
			+ "	INNER JOIN programma programma "
			+ "		ON progetto.ID_PROGRAMMA = programma.ID "
			+ "	LEFT JOIN ente ente "
			+ "		ON progetto.ID_ENTE_GESTORE_PROGETTO = ente.ID "
			+ " WHERE 	1=1"
			+ "		AND programma.POLICY = :policy "
			+ " 	AND	 ( :criterioRicerca IS NULL  "
			+ "			OR CONVERT(progetto.ID, CHAR) = :criterioRicerca "
			+ "			OR UPPER( progetto.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
			+ "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND	 ( COALESCE(:idsProgrammi) IS NULL  OR   programma.ID IN (:idsProgrammi) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR progetto.STATO IN (:stati) )",
			nativeQuery = true)
	public List<ProgettoEntity> findByPolicy(
			@Param("policy") String policy,
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "criterioRicercaLike") String criterioRicercaLike, 
			@Param(value = "idsProgrammi") List<String> idsProgrammi, 
			@Param(value = "stati") List<String> stati
			);

	
	@Query(value = "SELECT count(*)"
			+ " FROM "
			+ "		progetto progetto "
			+ "	INNER JOIN programma programma "
			+ "		ON progetto.ID_PROGRAMMA = programma.ID "
			+ "	LEFT JOIN ente ente "
			+ "		ON progetto.ID_ENTE_GESTORE_PROGETTO = ente.ID "
			+ " WHERE 	1=1"
			+ "		AND programma.POLICY = :policy "
			+ " 	AND	 ( :criterioRicerca IS NULL  "
			+ "			OR CONVERT(progetto.ID, CHAR) = :criterioRicerca "
			+ "			OR UPPER( progetto.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
			+ "			OR UPPER( progetto.NOME ) LIKE UPPER( :criterioRicercaLike ) "
			+ "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND	 ( COALESCE(:idsProgrammi) IS NULL  OR   programma.ID IN (:idsProgrammi) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR progetto.STATO IN (:stati) )",
			nativeQuery = true)
	public Long countByPolicy(
			@Param("policy") String policy,
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "criterioRicercaLike") String criterioRicercaLike, 
			@Param(value = "idsProgrammi") List<String> idsProgrammi, 
			@Param(value = "stati") List<String> stati
			);

	@Query(value = "SELECT DISTINCT progetto.STATO"
			+ " FROM progetto progetto "
			+ "	INNER JOIN programma programma "
			+ "		ON progetto.ID_PROGRAMMA = programma.ID "
			+ "	LEFT JOIN ente ente "
			+ "		ON progetto.ID_ENTE_GESTORE_PROGETTO = ente.ID "
			+ " WHERE  1=1"
		    + " 	AND	 ( :criterioRicerca IS NULL  "
			+ "			OR CONVERT(progetto.ID, CHAR) = :criterioRicerca "
			+ "			OR UPPER( progetto.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
		    + "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
		    + " 	AND	 ( COALESCE(:idsProgrammi) IS NULL  OR   programma.ID IN (:idsProgrammi) )"
			+ " 	AND  ( COALESCE(:policies) IS NULL 	OR   programma.POLICY IN (:policies) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR progetto.STATO IN (:stati) )",
		  nativeQuery = true)
	public List<String> findAllStati(
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "criterioRicercaLike") String criterioRicercaLike, 
			@Param(value = "policies") List<String> policies, 
			@Param(value = "idsProgrammi") List<String> idsProgrammi,
			@Param(value = "stati") List<String> stati
		);

			
	@Query(value = "SELECT DISTINCT progetto.STATO"
			+ " FROM "
			+ "		progetto progetto "
			+ "	INNER JOIN programma programma "
			+ "		ON progetto.ID_PROGRAMMA = programma.ID "
			+ "	LEFT JOIN ente ente "
			+ "		ON progetto.ID_ENTE_GESTORE_PROGETTO = ente.ID "
			+ " WHERE 	1=1"
			+ "		AND programma.POLICY = :policy "
			+ " 	AND	 ( :criterioRicerca IS NULL  "
			+ "			OR CONVERT(progetto.ID, CHAR) = :criterioRicerca "
			+ "			OR UPPER( progetto.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
		    + "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND	 ( COALESCE(:idsProgrammi) IS NULL  OR   programma.ID IN (:idsProgrammi) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR progetto.STATO IN (:stati) )",
			   nativeQuery = true)
	public List<String> findStatiByPolicy(
			@Param("policy") String policy,
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "criterioRicercaLike") String criterioRicercaLike, 
			@Param(value = "idsProgrammi") List<String> idsProgrammi,
			@Param(value = "stati") List<String> stati
		);

	@Query(value = "SELECT progetto.* "
			+ "FROM progetto progetto "
			+ "	INNER JOIN programma programma "
			+ "		ON progetto.ID_PROGRAMMA = programma.ID "
			+ "	LEFT JOIN ente ente "
			+ "		ON progetto.ID_ENTE_GESTORE_PROGETTO = ente.ID "
			+ "WHERE progetto.ID_PROGRAMMA = :idProgramma"
		    + " 	AND	 ( :criterioRicerca IS NULL  "
			+ "			OR CONVERT(progetto.ID, CHAR) = :criterioRicerca "
			+ "			OR UPPER( progetto.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
		    + "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND  ( COALESCE(:policies) IS NULL 	OR   programma.POLICY IN (:policies) )"
			+ " 	AND	 ( COALESCE(:idsProgrammi) IS NULL  OR   programma.ID IN (:idsProgrammi) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR progetto.STATO IN (:stati) )",
			nativeQuery = true)
	public List<ProgettoEntity> findProgettiPerReferenteDelegatoGestoreProgramma(
			@Param(value = "idProgramma") Long idProgramma, 
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "criterioRicercaLike") String criterioRicercaLike, 
			@Param(value = "policies") List<String> policies,
			@Param(value = "idsProgrammi") List<String> idsProgrammi,
			@Param(value = "stati") List<String> stati
		);

	
	@Query(value = "SELECT count(*) "
			+ "FROM progetto progetto "
			+ "	INNER JOIN programma programma "
			+ "		ON progetto.ID_PROGRAMMA = programma.ID "
			+ "	LEFT JOIN ente ente "
			+ "		ON progetto.ID_ENTE_GESTORE_PROGETTO = ente.ID "
			+ "WHERE progetto.ID_PROGRAMMA = :idProgramma"
			+ " 	AND	 ( :criterioRicerca IS NULL  "
			+ "			OR CONVERT(progetto.ID, CHAR) = :criterioRicerca "
			+ "			OR UPPER( progetto.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
			+ "			OR UPPER( progetto.NOME ) LIKE UPPER( :criterioRicercaLike ) "
			+ "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND  ( COALESCE(:policies) IS NULL 	OR   programma.POLICY IN (:policies) )"
			+ " 	AND	 ( COALESCE(:idsProgrammi) IS NULL  OR   programma.ID IN (:idsProgrammi) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR progetto.STATO IN (:stati) )",
			nativeQuery = true)
	public Long countProgettiPerReferenteDelegatoGestoreProgramma(
			@Param(value = "idProgramma") Long idProgramma, 
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "criterioRicercaLike") String criterioRicercaLike, 
			@Param(value = "policies") List<String> policies,
			@Param(value = "idsProgrammi") List<String> idsProgrammi,
			@Param(value = "stati") List<String> stati
			);

	

	@Query(value = "SELECT progetto.* "
			+ "FROM progetto progetto "
			+ "	INNER JOIN programma programma "
			+ "		ON progetto.ID_PROGRAMMA = programma.ID "
			+ "	LEFT JOIN ente ente "
			+ "		ON progetto.ID_ENTE_GESTORE_PROGETTO = ente.ID "
			+ "WHERE progetto.ID_PROGRAMMA = :idProgramma"
		    + " 	AND	 ( :criterioRicerca IS NULL  "
			+ "			OR CONVERT(progetto.ID, CHAR) = :criterioRicerca "
			+ "			OR UPPER( progetto.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
			+ "			OR UPPER( progetto.NOME ) LIKE UPPER( :criterioRicercaLike ) "
		    + "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND  ( COALESCE(:policies) IS NULL 	OR   programma.POLICY IN (:policies) )"
			+ " 	AND	 ( COALESCE(:idsProgrammi) IS NULL  OR   programma.ID IN (:idsProgrammi) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR progetto.STATO IN (:stati) )"
			+ "	 ORDER BY progetto.nome_breve "
			+ "  LIMIT :currPageIndex, :pageSize",
			nativeQuery = true)
	public List<ProgettoEntity> findProgettiPerReferenteDelegatoGestoreProgrammaPaginati(
			@Param(value = "idProgramma") Long idProgramma, 
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "criterioRicercaLike") String criterioRicercaLike, 
			@Param(value = "policies") List<String> policies,
			@Param(value = "idsProgrammi") List<String> idsProgrammi,
			@Param(value = "stati") List<String> stati,
			@Param(value = "currPageIndex") Integer currPageIndex, 
			@Param(value = "pageSize") Integer pageSize
		);

	@Query(value = "SELECT distinct progetto.STATO "
			+ "FROM progetto progetto "
			+ "	INNER JOIN programma programma "
			+ "		ON progetto.ID_PROGRAMMA = programma.ID "
			+ "	LEFT JOIN ente ente "
			+ "		ON progetto.ID_ENTE_GESTORE_PROGETTO = ente.ID "
			+ "WHERE progetto.ID_PROGRAMMA = :idProgramma"
			+ " 	AND	 ( :criterioRicerca IS NULL  "
			+ "			OR CONVERT(progetto.ID, CHAR) = :criterioRicerca "
			+ "			OR UPPER( progetto.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
			+ "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND  ( COALESCE(:policies) IS NULL 	OR   programma.POLICY IN (:policies) )"
			+ " 	AND	 ( COALESCE(:idsProgrammi) IS NULL  OR   programma.ID IN (:idsProgrammi) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR progetto.STATO IN (:stati) )",
			nativeQuery = true)
	public List<String> findStatiPerReferenteDelegatoGestoreProgramma(
			@Param(value = "idProgramma") Long idProgramma, 
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "criterioRicercaLike") String criterioRicercaLike, 
			@Param(value = "policies") List<String> policies,
			@Param(value = "idsProgrammi") List<String> idsProgrammi,
			@Param(value = "stati") List<String> stati
		);

	@Query(value = "SELECT p FROM ProgettoEntity p WHERE UPPER(p.cup) = UPPER(:cup) and (:idProgetto is null or p.id <> :idProgetto)")
	public List<ProgettoEntity> findAltroProgettoByCup(@Param("cup") String cup, @Param("idProgetto") Long idProgetto);

	
	@Query(value = ""
				 + " SELECT "
				 + "	 progetto.ID as id"
				 + "	,progetto.NOME_BREVE as nomeBreve"
				 + "	,progetto.STATO as stato"
				 + " FROM  "
				 + "	servizio ser "
				 + "	INNER JOIN progetto progetto"
				 + "	ON ser.ID_PROGETTO = progetto.ID "
				 + " WHERE 1=1 "
				 + "	AND ser.ID = :idServizio "
				 + "",
		   nativeQuery = true)
	List<ProgettoProjection> findProgettiByServizio(
			@Param(value = "idServizio") Long idServizio
		);
}
