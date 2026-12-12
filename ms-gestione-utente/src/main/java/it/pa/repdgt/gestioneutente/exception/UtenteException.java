package it.pa.repdgt.gestioneutente.exception;

import it.pa.repdgt.shared.exception.BaseException;
import it.pa.repdgt.shared.exception.CodiceErroreEnum;
import lombok.Getter;

@Getter
public class UtenteException  extends BaseException	{
	private static final long serialVersionUID = 4183828778797680729L;

	// Costruttori enum-first: titolo e messaggio utente vengono dal CodiceErroreEnum
	public UtenteException(CodiceErroreEnum codiceErroreEnum) {
		super(codiceErroreEnum);
	}

	public UtenteException(CodiceErroreEnum codiceErroreEnum, String dettaglio) {
		super(codiceErroreEnum, dettaglio);
	}

	public UtenteException(CodiceErroreEnum codiceErroreEnum, Throwable causa) {
		super(codiceErroreEnum, causa);
	}

	public UtenteException(CodiceErroreEnum codiceErroreEnum, String dettaglio, Throwable causa) {
		super(codiceErroreEnum, dettaglio, causa);
	}
}
