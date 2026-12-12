package it.pa.repdgt.surveymgmt.exception;

import it.pa.repdgt.shared.exception.BaseException;
import it.pa.repdgt.shared.exception.CodiceErroreEnum;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegistroAttivitaException extends BaseException {

	// Costruttori enum-first: titolo e messaggio utente vengono dal CodiceErroreEnum
	public RegistroAttivitaException(CodiceErroreEnum codiceErroreEnum) {
		super(codiceErroreEnum);
	}

	public RegistroAttivitaException(CodiceErroreEnum codiceErroreEnum, String dettaglio) {
		super(codiceErroreEnum, dettaglio);
	}

	public RegistroAttivitaException(CodiceErroreEnum codiceErroreEnum, Throwable causa) {
		super(codiceErroreEnum, causa);
	}

	public RegistroAttivitaException(CodiceErroreEnum codiceErroreEnum, String dettaglio, Throwable causa) {
		super(codiceErroreEnum, dettaglio, causa);
	}
}
