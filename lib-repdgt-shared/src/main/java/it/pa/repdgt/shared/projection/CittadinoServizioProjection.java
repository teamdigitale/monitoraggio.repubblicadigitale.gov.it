package it.pa.repdgt.shared.projection;

import java.util.Date;

public interface CittadinoServizioProjection {
	public Long getIdCittadino();

	public String getIdQuestionario();

	public String getStatoQuestionario();

	public Date getDataUltimoAggiornamento();
}
