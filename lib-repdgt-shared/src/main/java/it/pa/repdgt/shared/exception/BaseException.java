package it.pa.repdgt.shared.exception;

import java.io.Serializable;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class BaseException extends RuntimeException implements Serializable {
	private static final long serialVersionUID = 2372321570252042960L;

	protected CodiceErroreEnum codiceErroreEnum;
	
	// ---------------------------------------------------------------------
	// Ogni eccezione di business DEVE avere un CodiceErroreEnum: titolo e
	// messaggio per l'utente vengono da li'; il messaggio dell'eccezione e'
	// solo tecnico (log). Non esistono costruttori senza codice errore.
	// ---------------------------------------------------------------------

	/** Messaggio tecnico = descrizione tecnica del codice. */
	public BaseException(CodiceErroreEnum codiceErroreEnum) {
		super(codiceErroreEnum.getDescrizioneErrore());
		this.codiceErroreEnum = codiceErroreEnum;
	}

	/** Messaggio tecnico = dettaglio (es. id, nomi coinvolti); se vuoto, la descrizione del codice. */
	public BaseException(CodiceErroreEnum codiceErroreEnum, String dettaglio) {
		super(buildMessage(codiceErroreEnum, dettaglio));
		this.codiceErroreEnum = codiceErroreEnum;
	}

	public BaseException(CodiceErroreEnum codiceErroreEnum, Throwable causa) {
		super(codiceErroreEnum.getDescrizioneErrore(), causa);
		this.codiceErroreEnum = codiceErroreEnum;
	}

	public BaseException(CodiceErroreEnum codiceErroreEnum, String dettaglio, Throwable causa) {
		super(buildMessage(codiceErroreEnum, dettaglio), causa);
		this.codiceErroreEnum = codiceErroreEnum;
	}

	private static String buildMessage(CodiceErroreEnum codiceErroreEnum, String dettaglio) {
		return dettaglio == null || dettaglio.trim().isEmpty() ? codiceErroreEnum.getDescrizioneErrore() : dettaglio;
	}

	/** Titolo per l'utente (vuoto se il codice non ne definisce uno). */
	public String getTitolo() {
		return codiceErroreEnum == null ? "" : codiceErroreEnum.getTitolo();
	}

	/** Messaggio per l'utente finale, dal codice errore. */
	public String getMessaggioUtente() {
		return codiceErroreEnum == null ? null : codiceErroreEnum.getMessaggioUtente();
	}
}