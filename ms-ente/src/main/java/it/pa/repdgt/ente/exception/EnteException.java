package it.pa.repdgt.ente.exception;

import it.pa.repdgt.shared.exception.BaseException;
import it.pa.repdgt.shared.exception.CodiceErroreEnum;

public class EnteException extends BaseException {

	// Costruttori enum-first: titolo e messaggio utente vengono dal CodiceErroreEnum
	public EnteException(CodiceErroreEnum codiceErroreEnum) {
		super(codiceErroreEnum);
	}

	public EnteException(CodiceErroreEnum codiceErroreEnum, String dettaglio) {
		super(codiceErroreEnum, dettaglio);
	}

	public EnteException(CodiceErroreEnum codiceErroreEnum, Throwable causa) {
		super(codiceErroreEnum, causa);
	}

	public EnteException(CodiceErroreEnum codiceErroreEnum, String dettaglio, Throwable causa) {
		super(codiceErroreEnum, dettaglio, causa);
	}
}
