package it.pa.repdgt.shared.projection;

public interface UtenteProjection {
	String getCodiceFiscale();
	String getId();
	String getNome();
	String getCognome();
	String getStato();
	Boolean getAssociatoAUtente();
}