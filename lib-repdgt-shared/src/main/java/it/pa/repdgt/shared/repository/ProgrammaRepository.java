package it.pa.repdgt.shared.repository;

import it.pa.repdgt.shared.projection.ProgettoEnteSedeProjection;
import it.pa.repdgt.shared.projection.ProgettoEnteProjection;
import it.pa.repdgt.shared.projection.ProfiloProjection;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import it.pa.repdgt.shared.entity.ProgrammaEntity;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProgrammaRepository extends JpaRepository<ProgrammaEntity, Long> {

	@Query(value = "SELECT programma.ID "
			+ "FROM programma programma "
			+ "WHERE programma.ID_ENTE_GESTORE_PROGRAMMA = :idEnte ", 
			nativeQuery = true)
	public List<Long> findIdProgrammiByIdEnte(@Param(value = "idEnte") Long idEnte);

	@Query(value = "SELECT COUNT(*) "
			+ "FROM programma programma "
			+ "WHERE programma.ID_ENTE_GESTORE_PROGRAMMA = :idEnte", 
			nativeQuery = true)
	public int countProgrammiEnte(@Param(value = "idEnte") Long idEnte);

	@Query(value = "SELECT programma.ID_ENTE_GESTORE_PROGRAMMA "
			+ "FROM programma programma "
			+ "WHERE programma.ID = :idProgramma ",
			nativeQuery = true)
	public Long findIdEnteGestoreProgramma(@Param(value = "idProgramma") Long idProgramma);

	@Query(value = "SELECT * "
			+ "FROM programma programma "
			+ "WHERE programma.ID_ENTE_GESTORE_PROGRAMMA = :idEnte ",
			nativeQuery = true)
	public List<ProgrammaEntity> findProgrammiByIdEnte(@Param(value = "idEnte") Long idEnte);

	@Query(value = "SELECT distinct rdg.ID_PROGRAMMA "
			+ "FROM referente_delegati_gestore_programma rdg "
			+ "INNER JOIN programma p "
			+ "ON rdg.id_programma = p.id "
			+ "AND rdg.id_ente = p.id_ente_gestore_programma"
			+ "	WHERE rdg.CF_UTENTE = :cfUtente "
			+ " 	AND rdg.CODICE_RUOLO = :ruolo ",
			nativeQuery = true)
	List<Long> findDistinctIdProgrammiByRuoloUtente(
			@Param(value = "cfUtente") String cfUtente,
			@Param(value = "ruolo") String ruolo
	);

	@Query(value = "SELECT p FROM ProgrammaEntity p")
	public List<ProgrammaEntity> findAllEager();

	
	@Query(value = "SELECT p FROM ProgrammaEntity p WHERE p.id = :theId")
	public Optional<ProgrammaEntity> findById(@Param(value = "theId") Long idProgramma);

	
	public Optional<ProgrammaEntity> findByNome(String nomeProgramma);

	
	@Query(value = "SELECT p FROM ProgrammaEntity p WHERE p.codice = :theCodice")
	public Optional<ProgrammaEntity> findProgrammaByCodice(@Param(value = "theCodice") String codice);

	
	@Query(value = "SELECT p FROM ProgrammaEntity p WHERE UPPER(p.cup) = UPPER(:cup) and (:codice is null or p.codice <> :codice)")
	public List<ProgrammaEntity> findAltroProgrammaByCup(@Param("cup") String cup, @Param("codice") String codice);

 	//ricerca di altri programmi con stesso CUP

	@Query(value = "SELECT * FROM programma p", nativeQuery = true)
	public List<ProgrammaEntity> findAll();

	
	@Query(value = "SELECT programma.* "
			+ " FROM programma programma "
			+ "	LEFT JOIN ente ente "
			+ "		ON programma.ID_ENTE_GESTORE_PROGRAMMA = ente.ID "
			+ " WHERE  1=1 "
		    + " 	AND	 ( :criterioRicerca IS NULL  "
		    + "			OR programma.CODICE = :criterioRicerca "
		    + "			OR UPPER( programma.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
	        + "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND  ( COALESCE(:policies) IS NULL 	OR   programma.POLICY IN (:policies) ) "
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR programma.STATO IN (:stati) ) ",
		  nativeQuery = true)
	public List<ProgrammaEntity> findAll(
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "criterioRicercaLike") String criterioRicercaLike,
			@Param(value = "policies") List<String> policies, 
			@Param(value = "stati") List<String> stati
		);

	
	@Query(value = "SELECT programma.* "
			+ " FROM programma programma "
			+ "	LEFT JOIN ente ente "
			+ "		ON programma.ID_ENTE_GESTORE_PROGRAMMA = ente.ID "
			+ " WHERE  1=1 "
			+ " 	AND	 ( :criterioRicerca IS NULL  "
			+ "			OR programma.CODICE = :criterioRicerca "
			+ "			OR UPPER( programma.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
			+ "			OR UPPER( programma.NOME ) LIKE UPPER( :criterioRicercaLike ) "
			+ "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND  ( COALESCE(:policies) IS NULL 	OR   programma.POLICY IN (:policies) ) "
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR programma.STATO IN (:stati) ) "
			+ "	ORDER BY programma.nome_breve "
			+ " LIMIT :currPageIndex, :pageSize",
			nativeQuery = true)
	public List<ProgrammaEntity> findAllPaginati(
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "criterioRicercaLike") String criterioRicercaLike,
			@Param(value = "policies") List<String> policies, 
			@Param(value = "stati") List<String> stati,
			@Param(value = "currPageIndex") Integer currPageIndex, 
			@Param(value = "pageSize") Integer pageSize
			);

	
	@Query(value = "SELECT count(*) "
			+ " FROM programma programma "
			+ "	LEFT JOIN ente ente "
			+ "		ON programma.ID_ENTE_GESTORE_PROGRAMMA = ente.ID "
			+ " WHERE  1=1 "
			+ " 	AND	 ( :criterioRicerca IS NULL  "
			+ "			OR programma.CODICE = :criterioRicerca "
			+ "			OR UPPER( programma.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
			+ "			OR UPPER( programma.NOME ) LIKE UPPER( :criterioRicercaLike ) "
			+ "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND  ( COALESCE(:policies) IS NULL 	OR   programma.POLICY IN (:policies) ) "
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR programma.STATO IN (:stati) ) ",
			nativeQuery = true)
	public Long countAll(
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "criterioRicercaLike") String criterioRicercaLike,
			@Param(value = "policies") List<String> policies, 
			@Param(value = "stati") List<String> stati
			);

	
	@Query(value = "SELECT DISTINCT programma.*"
			+ " FROM "
			+ "		programma programma "
			+ " INNER JOIN "
			+ "		progetto progetto "
			+ " ON "
			+ "		programma.ID = progetto.ID_PROGRAMMA"
			+ "	LEFT JOIN ente ente "
			+ "		ON progetto.ID_ENTE_GESTORE_PROGETTO = ente.ID "
			+ " LEFT JOIN ente_partner entep ON progetto.id = entep.id_progetto\n"
			+ " WHERE  1=1"
			+ " 	AND	 ( :criterioRicerca IS NULL  "
		    + "			OR CONVERT(progetto.ID, CHAR) = :criterioRicerca "
		    + "			OR UPPER( progetto.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
		    + "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND  ( COALESCE(:policies) IS NULL 	OR   programma.POLICY IN (:policies) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR progetto.STATO IN (:stati) )"
			+ "		AND  ( COALESCE(:idsProgrammi) IS NULL OR progetto.ID_PROGRAMMA IN (:idsProgrammi) )"
			+ " 	AND ( :idEnte IS NULL OR progetto.ID_ENTE_GESTORE_PROGETTO = :idEnte OR entep.id_ente = :idEnte)",
		  nativeQuery = true)
	public List<ProgrammaEntity> findAllByProgettoFiltro(
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "criterioRicercaLike") String criterioRicercaLike, 
			@Param(value = "policies") List<String> policies, 
			@Param(value = "stati") List<String> stati,
			@Param(value = "idsProgrammi") List<String> idsProgrammi,
			@Param(value = "idEnte") String idEnte
		);

	
	@Query(value = "SELECT *"
			+ " FROM "
			+ "		programma programma  "
			+ "	LEFT JOIN "
			+ "		ente ente "
			+ "	ON "
			+ "		programma.ID_ENTE_GESTORE_PROGRAMMA = ente.ID "
			+ " WHERE 	1=1"
			+ "		AND programma.POLICY = :policy "
			+ " 	AND	 ( :criterioRicerca IS NULL  "
		    + "			OR UPPER( programma.CODICE ) = UPPER( :criterioRicerca ) "
		    + "			OR UPPER( programma.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
		    + "			OR UPPER( programma.NOME ) LIKE UPPER( :criterioRicercaLike ) "
	        + "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR programma.STATO IN (:stati) )"
			+ "	ORDER BY programma.nome_breve "
			+ " LIMIT :currPageIndex, :pageSize",
		   nativeQuery = true)
	public List<ProgrammaEntity> findProgrammiByPolicyPaginati(
				@Param("policy") String policy,
				@Param(value = "criterioRicerca") String criterioRicerca,
				@Param(value = "criterioRicercaLike") String criterioRicercaLike,
				@Param(value = "stati") List<String> stati,
				@Param(value = "currPageIndex") Integer currPageIndex, 
				@Param(value = "pageSize") Integer pageSize
			);

	
	@Query(value = "SELECT *"
			+ " FROM "
			+ "		programma programma  "
			+ "	LEFT JOIN "
			+ "		ente ente "
			+ "	ON "
			+ "		programma.ID_ENTE_GESTORE_PROGRAMMA = ente.ID "
			+ " WHERE 	1=1"
			+ "		AND programma.POLICY = :policy "
			+ " 	AND	 ( :criterioRicerca IS NULL  "
			+ "			OR UPPER( programma.CODICE ) = UPPER( :criterioRicerca ) "
			+ "			OR UPPER( programma.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
			+ "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR programma.STATO IN (:stati) )",
			nativeQuery = true)
	public List<ProgrammaEntity> findProgrammiByPolicy(
			@Param("policy") String policy,
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "criterioRicercaLike") String criterioRicercaLike,
			@Param(value = "stati") List<String> stati
			);

	
	@Query(value = "SELECT *"
			+ " FROM "
			+ "		programma programma  "
			+ "	LEFT JOIN "
			+ "		ente ente "
			+ "	ON "
			+ "		programma.ID_ENTE_GESTORE_PROGRAMMA = ente.ID "
			+ " WHERE 	1=1"
			+ "		AND programma.POLICY = :policy "
			+ " 	AND	 ( :criterioRicerca IS NULL  "
			+ "			OR UPPER( programma.CODICE ) = UPPER( :criterioRicerca ) "
			+ "			OR UPPER( programma.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
			+ "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR programma.STATO IN (:stati) )",
			nativeQuery = true)
	public List<ProgrammaEntity> findProgrammiByPolicyPaginati(
			@Param("policy") String policy,
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "criterioRicercaLike") String criterioRicercaLike,
			@Param(value = "stati") List<String> stati
			);

	
	@Query(value = "SELECT count(*)"
			+ " FROM "
			+ "		programma programma  "
			+ "	LEFT JOIN "
			+ "		ente ente "
			+ "	ON "
			+ "		programma.ID_ENTE_GESTORE_PROGRAMMA = ente.ID "
			+ " WHERE 	1=1"
			+ "		AND programma.POLICY = :policy "
			+ " 	AND	 ( :criterioRicerca IS NULL  "
			+ "			OR UPPER( programma.CODICE ) = UPPER( :criterioRicerca ) "
			+ "			OR UPPER( programma.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
			+ "			OR UPPER( programma.NOME ) LIKE UPPER( :criterioRicercaLike ) "
			+ "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR programma.STATO IN (:stati) )",
			nativeQuery = true)
	public Long countProgrammiByPolicy(
			@Param("policy") String policy,
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "criterioRicercaLike") String criterioRicercaLike,
			@Param(value = "stati") List<String> stati
			);

	
	@Query(value = "SELECT DISTINCT programma.*"
			+ " FROM "
			+ "		programma programma  "
			+ " INNER JOIN"
			+ "		progetto progetto"
			+ " ON "
			+ "		programma.ID = progetto.ID_PROGRAMMA"
			+ "	LEFT JOIN "
			+ "		ente ente "
			+ "	ON "
			+ "		progetto.ID_ENTE_GESTORE_PROGETTO = ente.ID "
			+ " WHERE 	1=1"
			+ "		AND programma.POLICY = :policy "
			+ " 	AND	 ( :criterioRicerca IS NULL  "
		    + "			OR CONVERT(progetto.ID, CHAR) = :criterioRicerca "
		    + "			OR UPPER( progetto.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
	        + "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR progetto.STATO IN (:stati) )"
			+ "		AND  ( COALESCE(:idsProgrammi) IS NULL OR progetto.ID_PROGRAMMA IN (:idsProgrammi) )",
		   nativeQuery = true)
	public List<ProgrammaEntity> findByPolicy(
				@Param("policy") String policy,
				@Param(value = "criterioRicerca") String criterioRicerca,
				@Param(value = "criterioRicercaLike") String criterioRicercaLike,
				@Param(value = "stati") List<String> stati,
				@Param(value = "idsProgrammi") List<String> idsProgrammi
			);

	
	@Query(value = "SELECT DISTINCT programma.STATO"
			+ " FROM programma programma"
			+ "	LEFT JOIN ente ente "
			+ "		ON programma.ID_ENTE_GESTORE_PROGRAMMA = ente.ID "
			+ " WHERE  1=1 "
		    + " 	AND	 ( :criterioRicerca IS NULL  "
		    + "			OR UPPER( programma.CODICE ) = UPPER( :criterioRicerca ) "
		    + "			OR UPPER( programma.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
	        + "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND  ( COALESCE(:policies) IS NULL 	OR   programma.POLICY IN (:policies) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR programma.STATO IN (:stati) )",
		  nativeQuery = true)
	public List<String> findAllStati(
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "criterioRicercaLike") String criterioRicercaLike,
			@Param(value = "policies") List<String> policies, 
			@Param(value = "stati") List<String> stati
		);

	
	@Query(value = "SELECT DISTINCT programma.POLICY"
			+ " FROM programma programma"
			+ "	LEFT JOIN ente ente "
			+ "		ON programma.ID_ENTE_GESTORE_PROGRAMMA = ente.ID "
			+ " WHERE  1=1 "
		    + " 	AND	 ( :criterioRicerca IS NULL  "
		    + "			OR UPPER( programma.CODICE ) = UPPER( :criterioRicerca )  "
		    + "			OR UPPER( programma.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
	        + "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND  ( COALESCE(:policies) IS NULL 	OR   programma.POLICY IN (:policies) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR programma.STATO IN (:stati) )",
			nativeQuery = true)
	public List<String> findAllPolicies(
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "criterioRicercaLike") String criterioRicercaLike,
			@Param(value = "policies") List<String> policies, 
			@Param(value = "stati") List<String> stati);

	
	@Query(value = "SELECT DISTINCT programma.POLICY"
			+ " FROM "
			+ "		programma programma"
			+ " INNER JOIN"
			+ "		progetto progetto"
			+ " ON "
			+ "		programma.ID = progetto.ID_PROGRAMMA"
			+ "	LEFT JOIN ente ente "
			+ "		ON progetto.ID_ENTE_GESTORE_PROGETTO = ente.ID "
			+ " LEFT JOIN ente_partner entep on entep.id_progetto = progetto.id\n"
			+ " WHERE  1=1 "
		    + " 	AND	 ( :criterioRicerca IS NULL  "
		    + "			OR CONVERT(progetto.ID, CHAR) = :criterioRicerca "
		    + "			OR UPPER( progetto.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
	        + "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND  ( COALESCE(:policies) IS NULL 	OR   programma.POLICY IN (:policies) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR progetto.STATO IN (:stati) )"
			+ "		AND  ( COALESCE(:idsProgrammi) IS NULL OR progetto.ID_PROGRAMMA IN (:idsProgrammi) )"
			+ " 	AND  ( :idEnte IS NULL OR progetto.id_ente_gestore_progetto = :idEnte OR entep.id_ente = :idEnte)",
		  nativeQuery = true)
	public List<String> findAllPoliciesByProgettoFiltro(
			@Param(value = "criterioRicerca") String criterioRicerca,
			@Param(value = "criterioRicercaLike") String criterioRicercaLike, 
			@Param(value = "policies") List<String> policies, 
			@Param(value = "stati") List<String> stati,
			@Param(value = "idsProgrammi") List<String> idsProgrammi,
			@Param(value = "idEnte") String idEnte
		);

	
	@Query(value = "SELECT DISTINCT programma.STATO"
			+ " FROM programma programma"
			+ " WHERE programma.id = :idProgramma",
			nativeQuery = true)
	public Optional<String> findStatoById (
			@Param(value = "idProgramma") Long idProgramma);

	
	@Query(value = "SELECT DISTINCT programma.POLICY"
			+ " FROM programma programma"
			+ " WHERE "
			+ "		programma.id = :idProgramma",
			nativeQuery = true)
	public Optional<String> findPolicyById (
			@Param(value = "idProgramma") Long idProgramma);

	
	@Query(value = "SELECT DISTINCT programma.STATO"
			+ " FROM programma programma "
			+ " WHERE  1=1"
			+ " 	AND programma.CF_UTENTE_REFERENTE_GESTORE = :codFiscale"
			+ " 	AND	 ( :nomeProgramma IS NULL  OR   programma.NOME LIKE %:nomeProgramma% )"
			+ " 	AND  ( COALESCE(:policies) IS NULL 	OR   programma.POLICY IN (:policies) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR programma.STATO IN (:stati) )",
		   nativeQuery = true)
	public Set<String> findStatiPerReferenteGestoreProgramma(
			@Param(value = "codFiscale") String codiceFiscale,
			@Param(value = "nomeProgramma") String nomeProgrammaLike, 
			@Param(value = "policies") List<String> policies, 
			@Param(value = "stati") List<String> stati);

	@Query(value = "SELECT DISTINCT programma.STATO"
			+ " FROM "
			+ "		progetto progetto "
			+ "		INNER JOIN programma programma ON programma.ID = progetto.ID_PROGRAMMA "
			+ " WHERE  1=1"
			+ " 	AND progetto.CF_UTENTE_REFERENTE_GESTORE = :codFiscale"
			+ " 	AND	 ( :nomeProgramma IS NULL  OR   programma.NOME LIKE %:nomeProgramma% )"
			+ " 	AND  ( COALESCE(:policies) IS NULL 	OR   programma.POLICY IN (:policies) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR programma.STATO IN (:stati) )",
		   nativeQuery = true)
	public Set<String> findStatiPerReferenteGestoreProgetto(
				@Param(value = "codFiscale") String codiceFiscale,
				@Param(value = "nomeProgramma") String nomeProgrammaLike, 
				@Param(value = "policies") List<String> policies, 
				@Param(value = "stati") List<String> stati
			);

	@Query(value = "SELECT DISTINCT programma.STATO"
			+ " FROM "
			+ "		ente_partner ente_partner "
			+ "     INNER JOIN progetto progetto   ON progetto.ID = ente_partner.ID_PROGETTO "
			+ "		INNER JOIN programma programma ON programma.ID = progetto.ID_PROGRAMMA "
			+ " WHERE 	1=1"
			+ " 	AND ente_partner.CF_UTENTE_REFERENTE_ENTE_PARTNER = :codFiscale"
			+ " 	AND	 ( :nomeProgramma IS NULL  OR   programma.NOME LIKE %:nomeProgramma% )"
			+ " 	AND  ( COALESCE(:policies) IS NULL 	OR   programma.POLICY IN (:policies) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR programma.STATO IN (:stati) )",
		   nativeQuery = true)
	public Set<String> findStatiPerReferenteEntePartner(
				@Param(value = "codFiscale") String codiceFiscale,
				@Param(value = "nomeProgramma") String nomeProgrammaLike, 
				@Param(value = "policies") List<String> policies, 
				@Param(value = "stati") List<String> stati
			);

	
	@Query(value = "SELECT DISTINCT programma.STATO"
			+ " FROM programma programma "
			+ " WHERE  1=1"
			+ " 	AND programma.CF_UTENTE_DELEGATO_GESTORE = :codFiscale"
			+ " 	AND	 ( :nomeProgramma IS NULL  OR   programma.NOME LIKE %:nomeProgramma% )"
			+ " 	AND  ( COALESCE(:policies) IS NULL 	OR   programma.POLICY IN (:policies) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR programma.STATO IN (:stati) )",
		   nativeQuery = true)
	public Set<String> findStatiPerDelegatoGestoreProgramma(
				@Param(value = "codFiscale") String codiceFiscale,
				@Param(value = "nomeProgramma") String nomeProgrammaLike, 
				@Param(value = "policies") List<String> policies, 
				@Param(value = "stati") List<String> stati
			);

	@Query(value = "SELECT DISTINCT programma.STATO"
			+ " FROM "
			+ "		progetto progetto "
			+ "		INNER JOIN programma programma ON programma.ID = progetto.ID_PROGRAMMA "
			+ " WHERE  1=1"
			+ " 	AND progetto.CF_UTENTE_DELEGATO_GESTORE = :codFiscale"
			+ " 	AND	 ( :nomeProgramma IS NULL  OR   programma.NOME LIKE %:nomeProgramma% )"
			+ " 	AND  ( COALESCE(:policies) IS NULL 	OR   programma.POLICY IN (:policies) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR programma.STATO IN (:stati) )",
		   nativeQuery = true)
	public Set<String> findStatiPerDelegatoGestoreProgetto(
				@Param(value = "codFiscale") String codiceFiscale,
				@Param(value = "nomeProgramma") String nomeProgrammaLike, 
				@Param(value = "policies") List<String> policies, 
				@Param(value = "stati") List<String> stati
			);

	@Query(value = "SELECT DISTINCT programma.STATO"
			+ " FROM "
			+ "		ente_partner ente_partner "
			+ "     INNER JOIN progetto progetto   ON progetto.ID = ente_partner.ID_PROGETTO "
			+ "		INNER JOIN programma programma ON programma.ID = progetto.ID_PROGRAMMA "
			+ " WHERE 	1=1"
			+ " 	AND ente_partner.CF_UTENTE_DELEGATO_ENTE_PARTNER = :codFiscale"
			+ " 	AND	 ( :nomeProgramma IS NULL  OR   programma.NOME LIKE %:nomeProgramma% )"
			+ " 	AND  ( COALESCE(:policies) IS NULL 	OR   programma.POLICY IN (:policies) )"
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR programma.STATO IN (:stati) )",
		   nativeQuery = true)
	public Set<String> findStatiPerDelegatoEntePartner(
				@Param(value = "codFiscale") String codiceFiscale,
				@Param(value = "nomeProgramma") String nomeProgrammaLike, 
				@Param(value = "policies") List<String> policies, 
				@Param(value = "stati") List<String> stati
			);

	
	@Query(value = "SELECT DISTINCT programma.STATO"
			+ " FROM "
			+ "		programma programma  "
			+ "	LEFT JOIN ente ente "
			+ "		ON programma.ID_ENTE_GESTORE_PROGRAMMA = ente.ID "
			+ " WHERE  1=1 "
			+ "		AND programma.POLICY = :policy "
		    + " 	AND	 ( :criterioRicerca IS NULL  "
		    + "			OR UPPER( programma.CODICE ) = UPPER( :criterioRicerca ) "
		    + "			OR UPPER( programma.NOME_BREVE ) LIKE UPPER( :criterioRicercaLike ) "
	        + "			OR UPPER( ente.NOME ) LIKE UPPER( :criterioRicercaLike ) ) "
			+ " 	AND  ( COALESCE(:stati) IS NULL  	OR programma.STATO IN (:stati) )",
		   nativeQuery = true)
	public Set<String> findStatiByPolicy(
				@Param("policy") String policy,
				@Param(value = "criterioRicerca") String criterioRicerca,
				@Param(value = "criterioRicercaLike") String criterioRicercaLike,
				@Param(value = "stati") List<String> stati
			);

	@Query(value = "SELECT DISTINCT programma.POLICY"
			+ " FROM programma programma "
			+ " WHERE programma.CF_UTENTE_REFERENTE_GESTORE = :codFiscale",
		   nativeQuery = true)
	public Set<String> findPoliciesPerReferenteGestoreProgramma(@Param(value = "codFiscale") String codiceFiscale);

	@Query(value = "SELECT DISTINCT programma.POLICY"
			+ " FROM "
			+ "		progetto progetto "
			+ "		INNER JOIN programma programma ON programma.ID = progetto.ID_PROGRAMMA "
			+ " WHERE progetto.CF_UTENTE_REFERENTE_GESTORE = :codFiscale",
		   nativeQuery = true)
	public Set<String> findPoliciesPerReferenteGestoreProgetto(@Param(value = "codFiscale") String codiceFiscale);

	@Query(value = "SELECT DISTINCT programma.POLICY"
			+ " FROM "
			+ "		ente_partner ente_partner "
			+ "     INNER JOIN progetto progetto   ON progetto.ID = ente_partner.ID_PROGETTO "
			+ "		INNER JOIN programma programma ON programma.ID = progetto.ID_PROGRAMMA "
			+ " WHERE ente_partner.CF_UTENTE_REFERENTE_ENTE_PARTNER = :codFiscale",
		   nativeQuery = true)
	public Set<String> findPoliciesPerReferenteEntePartner(@Param(value = "codFiscale") String codiceFiscale);

	@Query(value = "SELECT DISTINCT programma.POLICY"
			+ " FROM programma programma "
			+ " WHERE programma.CF_UTENTE_DELEGATO_GESTORE = :codFiscale",
		   nativeQuery = true)
	public Set<String> findPoliciesPerDelegatoGestoreProgramma(@Param(value = "codFiscale") String codiceFiscale);

	@Query(value = "SELECT DISTINCT programma.POLICY"
			+ " FROM "
			+ "		progetto progetto "
			+ "		INNER JOIN programma programma ON programma.ID = progetto.ID_PROGRAMMA "
			+ " WHERE progetto.CF_UTENTE_DELEGATO_GESTORE = :codFiscale",
		   nativeQuery = true)
	public Set<String> findPoliciesPerDelegatoGestoreProgetto(@Param(value = "codFiscale") String codiceFiscale);

	@Query(value = "SELECT DISTINCT programma.POLICY"
			+ " FROM "
			+ "		ente_partner ente_partner "
			+ "     RIGHT JOIN progetto progetto   ON progetto.ID = ente_partner.ID_PROGETTO "
			+ "		INNER JOIN programma programma ON programma.ID = progetto.ID_PROGRAMMA "
			+ " WHERE ente_partner.CF_UTENTE_DELEGATO_ENTE_PARTNER = :codFiscale",
		   nativeQuery = true)
	public Set<String> findPoliciesPerDelegatoEntePartner(@Param(value = "codFiscale") String codiceFiscale);

	@Query(value = "SELECT DISTINCT programma.POLICY"
			+ " FROM "
			+ "		programma programma  "
			+ " WHERE programma.POLICY = :policy",
		   nativeQuery = true)
	public Set<String> findPoliciesPerDSCU(@Param("policy") String policy);

	@Query(value = "SELECT COUNT(*) "
			+ "FROM programma programma "
			+ "WHERE programma.CODICE = :codice "
			+ "		AND programma.ID != :idProgramma", 
			nativeQuery = true)
	public int countProgrammiByCodice(
			@Param(value = "codice") String codice,
			@Param(value = "idProgramma") Long idProgramma);

     @Query(value = "SELECT p.* \n" + 
                    "FROM programma p \n" + 
                    "LEFT JOIN configurazione_minorenni cm ON cm.id_programma = p.id \n" + 
                    "WHERE 1=1 \n" + 
                    "  AND p.policy = :policy\n" + 
                    "   AND p.stato != \"TERMINATO\"\r\n" + 
                    "  AND cm.id IS NULL\n" + 
                    "  AND (\n" + 
                    "        :criterioRicerca IS NULL  \n" + 
                    "        OR CAST(p.CODICE AS CHAR) = :criterioRicerca \n" + 
                    "        OR UPPER(CAST(p.NOME_BREVE AS CHAR)) LIKE UPPER(:criterioRicercaLike) \n" + 
                    "        OR UPPER(CAST(p.NOME AS CHAR)) LIKE UPPER(:criterioRicercaLike)\n" + 
                    "      )", nativeQuery = true)
    List<ProgrammaEntity> getAllProgrammiDaAbilitare(@Param(value = "criterioRicerca") String criterioRicerca, @Param(value = "criterioRicercaLike") String criterioRicercaLike, @Param(value = "policy") String policy);

	
	@Query(value = "SELECT COUNT(*) "
			+ "FROM progetto p "
			+ "WHERE p.id = :idProgetto "
			+ "AND p.id_programma = :idProgramma ", nativeQuery = true)
	Integer getProgettoProgramma(@Param(value = "idProgetto")Long idProgetto,
			@Param(value = "idProgramma")Long idProgramma);

	@Query(value = "SELECT p.id as idProgramma, "
			+ "p.nome_breve as nomeProgramma, "
			+ "p.policy as policy, "
			+ "e.nome_breve as nomeEnte, "
			+ "e.id as idEnte, "
			+ "p.stato as statoP, "
			+ "rdgp.stato_utente as statoUtente, "
			+ "'Ente gestore programma' as profiloEnte "
			+ "FROM referente_delegati_gestore_programma rdgp "
			+ "INNER JOIN programma p "
			+ "on rdgp.id_programma = p.id "
			+ "AND rdgp.id_ente  = p.id_ente_gestore_programma "
			+ "INNER JOIN ente e "
			+ "on e.id = p.id_ente_gestore_programma "
			+ "WHERE rdgp.cf_utente = :codiceFiscale "
			+ "AND rdgp.codice_ruolo = :codiceRuolo", nativeQuery = true)
	List<ProfiloProjection> findProgrammiREGDEG(@Param(value = "codiceFiscale")String codiceFiscale,
			@Param(value = "codiceRuolo")String codiceRuolo);
	
	@Query(value = "SELECT DISTINCT p.id as idProgramma, "
			+ "p.nome_breve as nomeProgramma, "
			+ "p.policy as policy, "
			+ "pr.id as idProgetto, "
			+ "e.nome_breve as nomeEnte, "
			+ "e.id as idEnte, "
			+ "pr.NOME_BREVE as nomeBreveProgetto,"
			+ "pr.stato as statoP, "
			+ "rdgp.stato_utente as statoUtente, "
			+ "'Ente gestore di progetto' as profiloEnte "
			+ "FROM referente_delegati_gestore_progetto rdgp "
			+ "INNER JOIN progetto pr "
			+ "on rdgp.id_progetto = pr.id "
			+ "AND rdgp.id_ente  = pr.id_ente_gestore_progetto "
			+ "INNER JOIN ente e "
			+ "on e.id = pr.id_ente_gestore_progetto "
			+ "INNER JOIN programma p "
			+ "on pr.id_programma = p.id "
			+ "WHERE rdgp.cf_utente = :codiceFiscale "
			+ "AND rdgp.codice_ruolo = :codiceRuolo", nativeQuery = true)
	List<ProfiloProjection> findProgrammiProgettiREGPDEGP(@Param(value = "codiceFiscale")String codiceFiscale,
			@Param(value = "codiceRuolo")String codiceRuolo);
	
	@Query(value = "SELECT DISTINCT p.id as idProgramma, "
			+ "p.nome_breve as nomeProgramma, "
			+ "p.policy as policy, "
			+ "pr.id as idProgetto, "
			+ "e.nome_breve as nomeEnte, "
			+ "e.id as idEnte, "
			+ "pr.NOME_BREVE as nomeBreveProgetto, "
			+ "'Ente partner' as profiloEnte "
			+ "     FROM referente_delegati_partner rdp "
			+ "     INNER JOIN ente_partner ep "
			+ "           on rdp.id_progetto = ep.id_progetto "
			+ "           and rdp.id_ente = ep.id_ente"
			+ "     INNER JOIN ente e "
			+ "			  on e.id = ep.id_ente "
			+ "     INNER JOIN progetto pr "
			+ "           on ep.id_progetto = pr.id "
			+ "     INNER JOIN programma p "
			+ "           on pr.id_programma = p.id "
			+ "     WHERE rdp.cf_utente = :codiceFiscale "
			+ "		AND rdp.codice_ruolo = :codiceRuolo"
			+ "		AND (rdp.STATO_UTENTE <> 'TERMINATO' "
			+ "			 OR "
			+ "			 ep.terminato_singolarmente = false)", nativeQuery = true)
	List<ProfiloProjection> findProgrammiProgettiREPPDEPP(@Param(value = "codiceFiscale")String codiceFiscale,
			@Param(value = "codiceRuolo")String codiceRuolo);
	
	@Query(value = "SELECT DISTINCT p.id as idProgramma, "
			+ "			p.nome_breve as nomeProgramma, "
			+ "         p.policy as policy, "
			+ "			pr.id as idProgetto, "
			+ "			e.nome_breve as nomeEnte, "
			+ "			e.id as idEnte, "
			+ "			pr.NOME_BREVE as nomeBreveProgetto, "
			+ "			case " 
			+  "        when e.id = pr.id_ente_gestore_progetto then 'Ente gestore di progetto'\n"
			+ "         when e.id = p.id_ente_gestore_programma then 'Ente gestore di programma'\n"
			+ "         when e.id = ep.id_ente then 'Ente partner'\n"
			+ "         else ''\n"
			+ "         end as profiloEnte "
			+ "FROM progetto pr "
			+ "INNER JOIN (SELECT DISTINCT espf.ID_PROGETTO, espf.id_ente "
			+ "			FROM ente_sede_progetto_facilitatore espf "
			+ "			WHERE espf.ID_FACILITATORE = :codiceFiscale"
			+ "			AND RUOLO_UTENTE = :ruolo"
			+ "			AND STATO_UTENTE <> 'TERMINATO') espfl "
			+ "ON pr.id = espfl.id_progetto "
			+ "INNER JOIN ente e "
			+ "on e.id = espfl.id_ente "
			+ "INNER JOIN programma p "
			+ "on pr.id_programma = p.id "
			+ "left join ente_partner ep on ep.id_ente = espfl.id_ente ", nativeQuery = true)
	List<ProfiloProjection> findProgrammiProgettiFacVol(@Param(value = "codiceFiscale")String codiceFiscale,
			@Param(value = "ruolo")String ruolo);
	
	@Transactional
	@Modifying
	@Query(value = "UPDATE programma "
			+ "SET STATO = 'ATTIVO', "
			+ "DATA_ORA_AGGIORNAMENTO = CURRENT_TIMESTAMP, "
			+ "data_ora_attivazione_programma = CURRENT_TIMESTAMP "
			+ "WHERE ID = :idProgramma", nativeQuery = true)
	void updateStatoProgrammaToAttivo(@Param(value = "idProgramma")Long idProgramma);
	
	@Transactional
	@Modifying
	@Query(value = "UPDATE programma "
			+ "SET STATO_GESTORE_PROGRAMMA = 'ATTIVO', "
			+ "DATA_ORA_AGGIORNAMENTO = CURRENT_TIMESTAMP "
			+ "WHERE ID = :idProgramma", nativeQuery = true)
	void updateStatoGestoreProgrammaToAttivo(@Param(value = "idProgramma")Long idProgramma);
	
	@Query(value = "SELECT distinct p.id "
			+ "FROM progetto p "
			+ "INNER JOIN ente_sede_progetto_facilitatore espf "
			+ "ON p.ID = espf.ID_PROGETTO "
			+ "WHERE p.id_programma = :idProgramma "
			+ "AND p.STATO = 'NON ATTIVO'", nativeQuery = true)
	List<Long> getIdsProgettiAttivabili(@Param(value = "idProgramma")Long idProgramma);
	
	@Transactional
	@Modifying
	@Query(value = "UPDATE progetto "
			+ "SET STATO = 'ATTIVABILE' ,"
			+ "DATA_ORA_AGGIORNAMENTO = CURRENT_TIMESTAMP "
			+ "DATA_ORA_PROGETTO_ATTIVABILE = CURRENT_TIMESTAMP "
			+ "WHERE ID in (:idsProgetti)", nativeQuery = true)
	void rendiProgettiAttivabili(@Param(value = "idsProgetti")List<Long> idsProgetti);	
	
	@Transactional
	@Modifying
	@Query(value = "UPDATE progetto "
			+ "SET STATO_GESTORE_PROGETTO = 'ATTIVO', "
			+ "DATA_ORA_AGGIORNAMENTO = CURRENT_TIMESTAMP "
			+ "WHERE ID = :idProgetto", nativeQuery = true)
	void updateStatoGestoreProgettoInAttivo(@Param(value = "idProgetto")Long idProgetto);
	
	@Query(value = "SELECT p.id as idProgetto, p.STATO_GESTORE_PROGETTO as stato "
			+ "FROM progetto p "
			+ "WHERE p.id = :idProgetto "
			+ "AND p.id_programma = :idProgramma ", nativeQuery = true)
	ProgettoEnteProjection getProgettoEnteGestoreProgetto(@Param(value = "idProgetto")Long idProgetto,
			@Param(value = "idProgramma")Long idProgramma);
	
	@Query(value = "SELECT distinct ep.ID_PROGETTO as idProgetto, ep.ID_ENTE as idEnte, ep.STATO_ENTE_PARTNER as stato "
			+ "		FROM progetto p "
			+ "		INNER JOIN ente_partner ep "
			+ "		on p.ID = ep.ID_PROGETTO "
			+ "		INNER JOIN referente_delegati_partner  rdp "
			+ "		ON ep.ID_PROGETTO = rdp.ID_PROGETTO "
			+ "		AND ep.ID_ENTE = rdp.ID_ENTE"
			+ "		WHERE p.id = :idProgetto "
			+ "     AND p.id_programma = :idProgramma"
			+ "		AND ep.id_ente = :idEnte"
			+ "		AND rdp.CF_UTENTE = :codiceFiscale "
			+ "		AND rdp.CODICE_RUOLO = :ruolo "
			+ "     AND (ep.stato_ente_partner <> 'TERMINATO' "
			+ "                OR ep.terminato_singolarmente <> true)", nativeQuery = true)
	ProgettoEnteProjection findEntePartnerNonTerminatoPerProgettoAnIdEnteAndCodiceFiscaleReferenteDelegato(
			@Param(value = "idProgramma") Long idProgramma,
			@Param(value = "idProgetto")  Long idProgetto,
			@Param(value = "idEnte")      Long idEnte,
			@Param(value = "codiceFiscale")String codiceFiscale, 
			@Param(value = "ruolo")String ruolo);
	
	@Transactional
	@Modifying
	@Query(value = "UPDATE ente_partner "
			+ "SET STATO_ENTE_PARTNER = 'ATTIVO', "
			+ "DATA_ORA_AGGIORNAMENTO = CURRENT_TIMESTAMP "
			+ "WHERE ID_PROGETTO = :idProgetto "
			+ "AND ID_ENTE = :idEnte", nativeQuery = true)
	void updateStatoEntePartnerProgettoToAttivo(@Param(value = "idProgetto")Long idProgetto, 
			@Param(value = "idEnte")Long idEnte);
	
	@Query(value = "select esp.id_ente as idEnte, esp.id_sede as idSede, esp.id_progetto as idProgetto, esp.stato_sede as stato "
			+ "from ente_sede_progetto_facilitatore espf "
			+ "INNER JOIN ente_sede_progetto esp "
			+ "ON espf.id_progetto = esp.ID_PROGETTO "
			+ "AND espf.id_ente = esp.ID_ente "
			+ "AND espf.id_sede = esp.id_sede "
			+ "where espf.id_progetto = :idProgetto "
			+ "and espf.ID_FACILITATORE = :codiceFiscale "
			+ "and espf.RUOLO_UTENTE = :ruolo "
			+ "and esp.ID_ente = :idEnte", nativeQuery = true)
	List<ProgettoEnteSedeProjection> findSedePerProgrammaAndIdEnteAndCodiceFiscaleFacilitatoreVolontario(
			@Param(value = "idProgetto") Long idProgetto,
			@Param(value = "idEnte")     Long idEnte,
			@Param(value = "codiceFiscale")String codiceFiscale, 
			@Param(value = "ruolo")String ruolo);
	
	@Query(value = "SELECT COUNT(*) "
			+ "FROM referente_delegati_gestore_programma "
			+ "where cf_utente = :codiceFiscale "
			+ "and codice_ruolo = :ruolo "
			+ "and id_programma = :idProgramma", nativeQuery = true)
	Integer verificaUtenteRuoloDEGREGPerProgramma(@Param(value = "idProgramma")Long idProgramma, 
			@Param(value = "codiceFiscale")String codiceFiscale, 
			@Param(value = "ruolo")String ruolo);
	
	@Query(value = "SELECT COUNT(*) "
			+ "FROM referente_delegati_gestore_progetto "
			+ "where cf_utente = :codiceFiscale "
			+ "and codice_ruolo = :ruolo "
			+ "and id_progetto = :idProgetto", nativeQuery = true)
	Integer verificaUtenteRuoloDEGPREGPPerProgetto(@Param(value = "idProgetto")Long idProgetto, 
			@Param(value = "codiceFiscale")String codiceFiscale, 
			@Param(value = "ruolo")String ruolo);
	
	@Query(value = "SELECT COUNT(*) "
			+ "FROM referente_delegati_partner "
			+ "where cf_utente = :codiceFiscale "
			+ "and codice_ruolo = :ruolo "
			+ "and id_progetto = :idProgetto", nativeQuery = true)
	Integer verificaUtenteRuoloDEPPREPPPerProgetto(@Param(value = "idProgetto")Long idProgetto, 
			@Param(value = "codiceFiscale")String codiceFiscale, 
			@Param(value = "ruolo")String ruolo);
	
	@Transactional
	@Modifying
	@Query(value = "UPDATE ente_sede_progetto "
			+ "SET STATO_SEDE = 'ATTIVO', "
			+ "DATA_ORA_AGGIORNAMENTO = CURRENT_TIMESTAMP "
			+ "WHERE ID_PROGETTO = :idProgetto "
			+ "AND ID_ENTE = :idEnte "
			+ "AND ID_SEDE = :idSede", nativeQuery = true)
	void updateStatoSedeProgettoToAttivo(@Param(value = "idProgetto")Long idProgetto, 
			@Param(value = "idEnte")Long idEnte, 
			@Param(value = "idSede")Long idSede);
	
	@Transactional
	@Modifying
	@Query(value = "UPDATE referente_delegati_gestore_programma "
			+ "SET STATO_UTENTE = 'ATTIVO', "
			+ "DATA_ORA_AGGIORNAMENTO = CURRENT_TIMESTAMP "
			+ "WHERE ID_PROGRAMMA = :idProgramma "
			+ "AND CF_UTENTE = :codiceFiscale "
			+ "AND CODICE_RUOLO = :codiceRuolo "
			+ "AND STATO_UTENTE <> 'TERMINATO'", nativeQuery = true)
	void attivaREGDEG(@Param(value = "idProgramma")Long idProgramma, 
			@Param(value = "codiceFiscale")String codiceFiscale, 
			@Param(value = "codiceRuolo")String codiceRuolo);
	
	@Transactional
	@Modifying
	@Query(value = "UPDATE referente_delegati_gestore_progetto "
			+ "SET STATO_UTENTE = 'ATTIVO', "
			+ "DATA_ORA_AGGIORNAMENTO = CURRENT_TIMESTAMP "
			+ "WHERE ID_PROGETTO = :idProgetto "
			+ "AND CF_UTENTE = :codiceFiscale "
			+ "AND CODICE_RUOLO = :codiceRuolo "
			+ "AND STATO_UTENTE <> 'TERMINATO'", nativeQuery = true)
	void attivaREGPDEGP(@Param(value = "idProgetto")Long idProgetto, 
			@Param(value = "codiceFiscale")String codiceFiscale, 
			@Param(value = "codiceRuolo")String codiceRuolo);
	
	@Transactional
	@Modifying
	@Query(value = "UPDATE referente_delegati_partner "
			+ "SET STATO_UTENTE = 'ATTIVO', "
			+ "DATA_ORA_AGGIORNAMENTO = CURRENT_TIMESTAMP "
			+ "WHERE ID_PROGETTO = :idProgetto "
			+ "AND ID_ENTE = :idEnte "
			+ "AND CF_UTENTE = :codiceFiscale "
			+ "AND CODICE_RUOLO = :codiceRuolo "
			+ "AND STATO_UTENTE <> 'TERMINATO'", nativeQuery = true)
	void attivaREPPDEPP(@Param(value = "idProgetto")Long idProgetto, 
			@Param(value = "idEnte")Long idEnte, 
			@Param(value = "codiceFiscale")String codiceFiscale, 
			@Param(value = "codiceRuolo")String codiceRuolo);
	
	@Transactional
	@Modifying
	@Query(value = "UPDATE ente_sede_progetto_facilitatore "
			+ "SET STATO_UTENTE = 'ATTIVO', "
			+ "DATA_ORA_AGGIORNAMENTO = CURRENT_TIMESTAMP, "
			+ "DATA_ORA_ATTIVAZIONE = CURRENT_TIMESTAMP "
			+ "WHERE ID_PROGETTO = :idProgetto "
			+ "AND ID_ENTE = :idEnte "
			+ "AND ID_SEDE = :idSede "
			+ "AND ID_FACILITATORE = :codiceFiscale "
			+ "AND ruolo_utente = :codiceRuolo "
			+ "AND STATO_UTENTE <> 'TERMINATO'", nativeQuery = true)
	void attivaFACVOL(@Param(value = "idProgetto")Long idProgetto, 
			@Param(value = "idEnte")Long idEnte, 
			@Param(value = "idSede")Long idSede, 
			@Param(value = "codiceFiscale")String codiceFiscale, 
			@Param(value = "codiceRuolo")String codiceRuolo);
}
