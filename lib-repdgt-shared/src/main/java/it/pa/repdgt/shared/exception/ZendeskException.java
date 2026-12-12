package it.pa.repdgt.shared.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ZendeskException extends BaseException {

	// Costruttori enum-first: titolo e messaggio utente vengono dal CodiceErroreEnum
	public ZendeskException(CodiceErroreEnum codiceErroreEnum) {
		super(codiceErroreEnum);
	}

	public ZendeskException(CodiceErroreEnum codiceErroreEnum, String dettaglio) {
		super(codiceErroreEnum, dettaglio);
	}

	public ZendeskException(CodiceErroreEnum codiceErroreEnum, Throwable causa) {
		super(codiceErroreEnum, causa);
	}

	public ZendeskException(CodiceErroreEnum codiceErroreEnum, String dettaglio, Throwable causa) {
		super(codiceErroreEnum, dettaglio, causa);
	}
}
