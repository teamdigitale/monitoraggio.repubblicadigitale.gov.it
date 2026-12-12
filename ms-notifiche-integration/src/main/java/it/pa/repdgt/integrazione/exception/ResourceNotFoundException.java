package it.pa.repdgt.integrazione.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import it.pa.repdgt.shared.exception.BaseException;
import it.pa.repdgt.shared.exception.CodiceErroreEnum;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@ResponseStatus(code = HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends BaseException {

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
