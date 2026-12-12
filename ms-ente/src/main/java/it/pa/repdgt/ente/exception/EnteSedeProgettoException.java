package it.pa.repdgt.ente.exception;

import it.pa.repdgt.shared.exception.BaseException;
import it.pa.repdgt.shared.exception.CodiceErroreEnum;

public class EnteSedeProgettoException extends BaseException {

	// Costruttori enum-first: titolo e messaggio utente vengono dal CodiceErroreEnum
	public EnteSedeProgettoException(CodiceErroreEnum codiceErroreEnum) {
		super(codiceErroreEnum);
	}

	public EnteSedeProgettoException(CodiceErroreEnum codiceErroreEnum, String dettaglio) {
		super(codiceErroreEnum, dettaglio);
	}

	public EnteSedeProgettoException(CodiceErroreEnum codiceErroreEnum, Throwable causa) {
		super(codiceErroreEnum, causa);
	}

	public EnteSedeProgettoException(CodiceErroreEnum codiceErroreEnum, String dettaglio, Throwable causa) {
		super(codiceErroreEnum, dettaglio, causa);
	}
}
