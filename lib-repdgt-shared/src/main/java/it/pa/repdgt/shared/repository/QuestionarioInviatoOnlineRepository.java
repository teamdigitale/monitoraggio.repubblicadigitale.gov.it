package it.pa.repdgt.shared.repository;

import it.pa.repdgt.shared.entity.QuestionarioInviatoOnlineEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionarioInviatoOnlineRepository extends JpaRepository<QuestionarioInviatoOnlineEntity, String> {

	public Optional<QuestionarioInviatoOnlineEntity> findByIdQuestionarioCompilatoAndCodiceFiscale(String idQuestionarioCompilato, String codiceFiscaleCittadino);

	
	public Optional<QuestionarioInviatoOnlineEntity> findByIdQuestionarioCompilatoAndToken(String idQuestionarioCompilato, String token);
}
