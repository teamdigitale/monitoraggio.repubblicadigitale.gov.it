package it.pa.repdgt.gestioneutente.exception;

import it.pa.repdgt.shared.exception.BaseException;
import it.pa.repdgt.shared.exception.CodiceErroreEnum;
import lombok.Getter;

@Getter
public class UtenteXRuoloException extends BaseException {
	private static final long serialVersionUID = -2408925357949957553L;

	// Costruttori enum-first: titolo e messaggio utente vengono dal CodiceErroreEnum
	public UtenteXRuoloException(CodiceErroreEnum codiceErroreEnum) {
		super(codiceErroreEnum);
	}

	public UtenteXRuoloException(CodiceErroreEnum codiceErroreEnum, String dettaglio) {
		super(codiceErroreEnum, dettaglio);
	}

	public UtenteXRuoloException(CodiceErroreEnum codiceErroreEnum, Throwable causa) {
		super(codiceErroreEnum, causa);
	}

	public UtenteXRuoloException(CodiceErroreEnum codiceErroreEnum, String dettaglio, Throwable causa) {
		super(codiceErroreEnum, dettaglio, causa);
	}
}
