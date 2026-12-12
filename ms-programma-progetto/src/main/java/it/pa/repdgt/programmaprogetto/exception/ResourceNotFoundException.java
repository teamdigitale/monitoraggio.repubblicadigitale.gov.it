package it.pa.repdgt.programmaprogetto.exception;

import it.pa.repdgt.shared.exception.BaseException;
import it.pa.repdgt.shared.exception.CodiceErroreEnum;
import lombok.Getter;

@Getter
public class ResourceNotFoundException extends BaseException {
	private static final long serialVersionUID = 4751093921632088853L;

	// Costruttori enum-first: titolo e messaggio utente vengono dal CodiceErroreEnum
	public ResourceNotFoundException(CodiceErroreEnum codiceErroreEnum) {
		super(codiceErroreEnum);
	}

	public ResourceNotFoundException(CodiceErroreEnum codiceErroreEnum, String dettaglio) {
		super(codiceErroreEnum, dettaglio);
	}

	public ResourceNotFoundException(CodiceErroreEnum codiceErroreEnum, Throwable causa) {
		super(codiceErroreEnum, causa);
	}

	public ResourceNotFoundException(CodiceErroreEnum codiceErroreEnum, String dettaglio, Throwable causa) {
		super(codiceErroreEnum, dettaglio, causa);
	}
}
