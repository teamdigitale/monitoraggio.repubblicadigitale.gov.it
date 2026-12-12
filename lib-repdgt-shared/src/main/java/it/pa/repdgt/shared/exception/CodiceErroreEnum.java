package it.pa.repdgt.shared.exception;

import lombok.Getter;

@Getter
public enum CodiceErroreEnum {
	 C01("Errore Risorsa non trovata", "SI È VERIFICATO UN ERRORE", "Errore Risorsa non trovata") 
	,C02("Errore storicizzazione ente", "SI È VERIFICATO UN ERRORE", "Errore storicizzazione ente") 
	,C03("Errore Utente con ruolo DEGP/REGP non definito per il progetto", "SI È VERIFICATO UN ERRORE", "Errore Utente con ruolo DEGP/REGP non definito per il progetto") 
	,C04("Errore Utente con ruolo DEG/REG non definito per il programma", "SI È VERIFICATO UN ERRORE", "Errore Utente con ruolo DEG/REG non definito per il programma") 
	,C05("Errore Utente con ruolo DEPP/REPP non definito per il progetto", "SI È VERIFICATO UN ERRORE", "Errore Utente con ruolo DEPP/REPP non definito per il progetto") 
	,C06("Errore Combinazione (Programma,Progetto) non trovata", "SI È VERIFICATO UN ERRORE", "Errore Combinazione (Programma,Progetto) non trovata") 

	,G01("Errore Generico", "SI È VERIFICATO UN ERRORE", "Ti invitiamo a riprovare più tardi")
	,G02("Errore richiesta errata", "SI È VERIFICATO UN ERRORE", "Errore Richiesta errata")
	,G03("Errore pagina richiesta non esistente", "SI È VERIFICATO UN ERRORE", "Errore Pagina richiesta non esistente")
	,G04("La tua richiesta è stata bloccata perché il contenuto include caratteri non validi. Se pensi che ci sia un errore, contatta il supporto.", "Inserimento non consentito", "La tua richiesta è stata bloccata perché il contenuto include caratteri non validi. Se pensi che ci sia un errore, contatta il supporto.")
	
	,R01("Errore Ruolo già esistente", "NOME RUOLO GIÀ IN USO", "Il nome inserito risulta associato a un altro ruolo. Inserisci un nome ruolo differente")
	,R02("Errore impossibile aggiornare il ruolo", "ERRORE AGGIORNAMENTO RUOLO", "Errore impossibile aggiornare il ruolo")
	,R03("Errore impossibile cancellare il ruolo DTD/DSCU", "ERRORE CANCELLAZIONE RUOLO", "Errore impossibile cancellare il ruolo DTD/DSCU")
	,R04("Errore impossibile cancellare il ruoli predefiniti", "ERRORE CANCELLAZIONE RUOLO", "Errore impossibile cancellare il ruoli predefiniti")
	,R05("Errore impossibile cancellare ruolo associato ad utente", "ERRORE CANCELLAZIONE RUOLO", "Errore impossibile cancellare ruolo associato ad utente")
	,R06("Errore impossibile cancellare ruolo", "ERRORE CANCELLAZIONE RUOLO", "Errore impossibile cancellare ruolo")
	,R07("Errore impossibile attivare il ruolo per l'utente", "ERRORE ATTIVAZIONE RUOLO", "Errore impossibile attivare il ruolo per l'utente")
	,R08("Errore Tipologia ruolo non presente", "ERRORE TIPOLOGIA RUOLO", "Errore Tipologia ruolo non presente")
	,R09("Errore Impossibile aggiornare ruolo predefinito", "ERRORE AGGIORNAMENTO RUOLO", "Errore Impossibile aggiornare ruolo predefinito") 
	,R10("Errore Impossibile cancellare i ruoli di DTD e DSCU", "ERRORE CANCELLAZIONE RUOLO", "Errore Impossibile cancellare i ruoli di DTD e DSCU")
	,R11("Errore Impossibile cancellare i ruoli predefiniti", "ERRORE CANCELLAZIONE RUOLO", "Errore Impossibile cancellare i ruoli predefiniti")
	,R12("Errore Impossibile cancellare i ruoli associati agli utenti", "ERRORE CANCELLAZIONE RUOLO", "Errore Impossibile cancellare i ruoli associati agli utenti")
	,R13("Errore Impossibile assegnare un ruolo predefinito all'infuori di DTD e DSCU", "ERRORE ASSEGNAZIONE RUOLO", "Errore Impossibile assegnare un ruolo predefinito all'infuori di DTD e DSCU")
	,R14("Errore Il codice ruolo inserito non corrisponde a nessun ruolo esistente", "ERRORE CODICE RUOLO", "Errore Il codice ruolo inserito non corrisponde a nessun ruolo esistente")
	,R15("Errore Impossibile cancellare un ruolo non associato all'utente", "ERRORE CANCELLAZIONE RUOLO", "Errore Impossibile cancellare un ruolo non associato all'utente")
	,RG01("Errore impossibile creare associazione ruolo al gruppo", "ERRORE CREAZIONE ASSOCIAZIONE RUOLO", "Errore impossibile creare associazione ruolo al gruppo")
	,RG02("Errore impossibile aggiornare associazione ruolo al gruppo", "ERRORE AGGIORNAMENTO ASSOCIAZIONE RUOLO", "Errore impossibile aggiornare associazione ruolo al gruppo")
	
	,U01("Errore utente con codice fiscale già presente", "CODICE FISCALE GIÀ IN USO", "Il codice fiscale inserito risulta associato a un altro utente. Ti invitiamo a verificarne la correttezza")
	,U02("Errore cancellazione utente con ruolo associato", "ERRORE CANCELLAZIONE UTENTE", "L'utente non può essere cancellato perché ha un ruolo associato")
	,U03("Errore l'utente con codice fiscale possiede già il ruolo", "RUOLO GIÀ ASSEGNATO ALL'UTENTE", "L'utente con codice fiscale possiede già il ruolo")
	,U04("Errore impossibile associare il ruolo all'utente", "ERRORE ASSEGNAZIONE RUOLO", "impossibile associare il ruolo all'utente")
	,U05("Errore Impossibile cancellare ruolo non associato all'utente", "ERRORE CANCELLAZIONE RUOLO", "Impossibile cancellare, ruolo non associato all'utente")
	,U06("Errore ruolo non definito per l'utente", "ERRORE RUOLO NON DEFINITO", "Ruolo non definito per l'utente")
	,U08("Errore codice fiscale non specificato", "ERRORE CODICE FISCALE NON SPECIFICATO", "Codice fiscale non specificato")
	,U09("Errore impossibile aggiungere ruolo all'utente", "ERRORE AGGIORNAMENTO UTENTE", "Impossibile aggiungere ruolo all'utente")
	,U10("Errore impossibile cancellare ruolo all'utente", "ERRORE CANCELLAZIONE RUOLO", "Impossibile cancellare ruolo all'utente")
	,U11("Errore utente non trovato", "ERRORE UTENTE NON TROVATO", "Impossibile recuperare l'utente")
	,U12("Errore impossibile cancellare un utente che non esiste", "ERRORE CANCELLAZIONE UTENTE", "L'utente non è presente su Facilita")
	,U13("Errore Impossibile cancellare l'utente con codice fiscale poiché ha almeno un ruolo associato", "ERRORE CANCELLAZIONE UTENTE", "Errore Impossibile cancellare l'utente con codice fiscale poiché ha almeno un ruolo associato")
	,U14("Errore Impossibile assegnare il ruolo", "ERRORE ASSEGNAZIONE RUOLO", "Impossibile assegnare il ruolo a l'utente")
	,U15("Errore Impossibile assegnare il ruolo poiché l'utente non esiste", "ERRORE ASSEGNAZIONE RUOLO", "Impossibile assegnare il ruolo poiché l'utente non esiste")
	,U16("Errore L'utente ha già il ruolo assegnato", "RUOLO GIÀ ASSEGNATO ALL'UTENTE", "Seleziona un altro ruolo")
	,U18("Errore Associazione tra utente e ruolo non trovata.", "ERRORE ASSOCIAZIONE RUOLO", "Associazione tra utente e ruolo non trovata.") 
	,U19("Errore export csv utenti", "ERRORE", "Impossibile esportare il file csv degli utenti")
	,U20("Errore utente con codice fiscale non esistente", "UTENTE NON TROVATO", "L'utente non è presente su Facilita")
	,U21("Errore email utente già esistente", "EMAIL GIÀ IN USO", "L'indirizzo email inserito risulta già registrato sulla piattaforma. Inserisci un nuovo indirizzo email per completare la registrazione dell'utente")
	,U23("Errore utente con codice fiscale già presente sul servizio indicato", "CITTADINO GIÀ ASSOCIATO AL SERVIZIO", "Inserisci un nuovo cittadino da associare al servizio")
	,S01("Errore file upload cittadino non valido", "CARICAMENTO NON RIUSCITO", "Non è stato possibile caricare la lista cittadini. Ti invitiamo a riprovare più tardi")
	,S02("Errore export csv servizio", "ELENCO NON SCARICATO", "Non è stato possibile scaricare l'elenco servizi. Ti invitiamo a riprovare più tardi")
	,S04("Errore creazione servizio. Nessun questionario template associato al programma", "ERRORE CREAZIONE SERVIZIO", "Impossibile creare il servizio")
	,S05("Errore creazione servizio. Utente non ha ruolo FACILITATORE o VOLONTARIO", "ERRORE CREAZIONE SERVIZIO", "Utente non ha ruolo FACILITATORE o VOLONTARIO")
	,S06("Errore aggiornamento servizio. Utente non ha ruolo FACILITATORE o VOLONTARIO", "ERRORE AGGIORNAMENTO SERVIZIO", "Utente non ha ruolo FACILITATORE o VOLONTARIO")
	,S07("Errore impossibile eliminare il servizio.", "ERRORE ELIMINAZIONE SERVIZIO", "Impossibile eliminare il servizio.")
	,S08("Errore creazione servizio. Servizio con stesso nome già esistente", "NOME SERVIZIO GIÀ IN USO", "Il nome inserito risulta associato a un altro servizio. Inserisci un nome servizio differente")
	,S09("Errore servizio non esistente", "SERVIZIO NON TROVATO", "Impossibile trovare il servizio richiesto")
	,S10("Il servizio che vuoi creare riporta gli stessi dati di un servizio già esistente per la stessa data. Per creare una nuovo servizio, assicurati di differenziare almeno un'informazione, per esempio il nome o la descrizione", "ERRORE CREAZIONE SERVIZIO", "Il servizio che vuoi creare riporta gli stessi dati di un servizio già esistente per la stessa data. Per creare una nuovo servizio, assicurati di differenziare almeno un'informazione, per esempio il nome o la descrizione")
	,S11("Errore creazione servizio", "ERRORE CREAZIONE SERVIZIO", "Impossibile creare il servizio")
	
	,SD01("Errore creazione sede", "NOME SEDE GIÀ IN USO", "Il nome inserito risulta associato a un'altra sede. Inserisci un nome sede differente")
	,SD02("Errore aggiornamento sede", "NUOVO NOME SEDE GIÀ IN USO", "Il nuovo nome inserito risulta associato a un'altra sede. Inserisci un nome sede differente")

	,Q01("Errore questionario template inesistente", "QUESTIONARIO TEMPLATE NON TROVATO", "Questionario template inesistente") 
	,Q02("Errore Il questionario risulta già compilato", "QUESTIONARIO GIÀ COMPILATO", "Il questionario risulta già compilato")
	,QT01("Errore export csv questionari template", "ELENCO NON SCARICATO", "Non è stato possibile scaricare l'elenco questionari. Ti invitiamo a riprovare più tardi")
	,QT02("Errore impossibile aggiornare il questionario", "NUOVO NOME QUESTIONARIO GIÀ IN USO", "Il nuovo nome inserito risulta associato a un altro questionario. Inserisci un nome questionario differente")
	,QT03("Errore impossibile cancellare il questionario", "ERRORE CANCELLAZIONE QUESTIONARIO", "Impossibile cancellare il questionario. Ti invitiamo a riprovare più tardi")
	,QT04("Errore impossibile recuperare il questionario poichè inesistente su MongoDB", "ERRORE RECUPERO QUESTIONARIO", "Impossibile recuperare il questionario. Ti invitiamo a riprovare più tardi")
	,QT05("Errore impossibile recuperare il questionario poichè inesistente su MySql", "ERRORE RECUPERO QUESTIONARIO", "Impossibile recuperare il questionario. Ti invitiamo a riprovare più tardi")
	,QT06("Errore impossibile avere un programma senza associato alcun questionario template", "ERRORE CREAZIONE PROGRAMMA", "Impossibile creare un programma senza questionario associato")
	,QT07("Errore impossibile salvare il questionario template perchè id questionario template già esistente", "ERRORE SALVATAGGIO QUESTIONARIO TEMPLATE", "Impossibile salvare il questionario template")
	,QT08("Errore creazione questionario compilato. SezioneQuestionarioQ3 attualmente associata al servizio del cittadino non presente su MongoDB.", "ERRORE CREAZIONE QUESTIONARIO COMPILATO", "Impossibile compilare il questionario. Associazione servizio-cittadino non trovata")

	,QC01("Errore questionario compilato non presente su mySql", "ERRORE RECUPERO QUESTIONARIO", "Questionario compilato non presente sul sistema")
	,QC02("Errore questionario compilato non presente su MongoDB", "ERRORE RECUPERO QUESTIONARIO", "Questionario compilato non presente sul sistema")

	,CIT01("Errore upload cittadini", "CARICAMENTO NON RIUSCITO", "Non è stato possibile caricare la lista cittadini. Ti invitiamo a riprovare più tardi")
	,CIT02("Errore impossibile aggiornare cittadino", "ERRORE AGGIORNAMENTO CITTADINO", "Impossibile aggiornare cittadino. Ti invitiamo a riprovare più tardi")
	,CIT03("Errore export csv cittadini", "ELENCO NON SCARICATO", "Non è stato possibile scaricare l'elenco cittadini. Ti invitiamo a riprovare più tardi")
	,CIT04("Il codice fiscale deve essere composto da 16 caratteri", "CODICE FISCALE NON VALIDO", "Il codice fiscale deve essere composto da 16 caratteri")
	,CIT05("Il cittadino deve avere almeno 14 anni", "ETÀ NON SUFFICIENTE", "Il cittadino deve avere almeno 14 anni")
	,CIT06("Il cittadino deve essere maggiorenne", "CITTADINO MINORENNE", "Il cittadino deve essere maggiorenne")
	,CIT07("Errore nella data di nascita", "DATA DI NASCITA NON VALIDA", "La data di nascita inserita non è corretta")
	,CIT08("Il dato inviato non è corretto", "DATO NON VALIDO", "Il dato inviato non è corretto")
	,CIT09("Impossibile salvare il dato", "DATO NON SALVATO", "Non è stato possibile salvare il dato. Ti invitiamo a riprovare più tardi")

	,RA01("Utente operatore non trovato", "UTENTE OPERATORE NON TROVATO", "Operatore non trovato")
	,RA02("Registro attività non trovato", "REGISTRO ATTIVITÀ NON TROVATO", "Il registro attività richiesto non esiste")
	,RA03("Sede non trovata", "SEDE NON TROVATA", "La sede indicata non esiste")
	,RA04("Non hai i permessi per accedere a questa pagina", "ACCESSO NON CONSENTITO", "Non hai i permessi per accedere a questa pagina")
	,RA05("Nome file non valido", "FILE NON VALIDO", "Il nome del file non è valido")
	
	,E01("Errore invio email", "ERRORE INVIO EMAIL", "Errore invio email")
	
	,EN01("Errore export csv enti", "ELENCO NON SCARICATO", "Non è stato possibile scaricare l'elenco enti. Ti invitiamo a riprovare più tardi")
	,EN02("Errore file upload enti non valido", "CARICAMENTO NON RIUSCITO", "Non è stato possibile caricare la lista enti partner. Ti invitiamo a riprovare più tardi")
	,EN03("Errore Impossibile assegnare ente come gestore del programma", "ERRORE ASSEGNAZIONE GESTORE PROGRAMMA", "Impossibile assegnare ente come gestore del programma")
	,EN04("Errore Impossibile assegnare referente/delegato ente partner per progetto", "REFERENTE O DELEGATO GIÀ ASSOCIATO ALL'ENTE", "Inserisci un nuovo referente o delegato da associare all'ente partner del progetto")
	,EN05("Errore file upload enti partner non valido", "CARICAMENTO NON RIUSCITO", "Non è stato possibile caricare la lista enti partner. Ti invitiamo a riprovare più tardi")
	,EN06("Errore Impossibile terminare/cancellare associazione referente", "RIMOZIONE NON CONSENTITA", "Il referente/delegato non può essere rimosso, perché è l'unico attivo sull'ente partner")
	,EN07("Errore Impossibile associare facilitatore/volontario sulla sede-ente-progetto", "FACILITATORE O VOLONTARIO GIÀ ASSOCIATO", "Inserisci un nuovo facilitatore o volontario da associare")
	,EN08("Errore Impossibile cancellare associazione facilitatore/volontario sulla sede-ente-progetto", "RIMOZIONE NON CONSENTITA", "Non puoi rimuovere il facilitatore o volontario dalla sede o dall'ente o dal progetto")
	,EN09("Errore Impossibile terminare/cancellare associazione Ente-Sede-Progetto", "ERRORE TERMINAZIONE/CANCELLAZIONE ASSOCIAZIONE", "Impossibile terminare/cancellare associazione. Ti invitiamo a riprovare più tardi")
	,EN10("Errore ente con codice fiscale già presente", "CODICE FISCALE GIÀ IN USO", "Il codice fiscale inserito risulta associato a un altro ente. Ti invitiamo a verificarne la correttezza")
	,EN11("Errore Impossibile assegnare referente/delegato ente gestore programma per il programma ", "REFERENTE O DELEGATO GIÀ ASSOCIATO ALL'ENTE", "Inserisci un nuovo referente o delegato da associare all'ente gestore di programma")
	,EN12("Errore Impossibile assegnare referente/delegato ente gestore progetto per il progetto ", "REFERENTE O DELEGATO GIÀ ASSOCIATO ALL'ENTE", "Inserisci un nuovo referente o delegato da associare all'ente gestore di progetto")
	,EN13("Errore Impossibile aggiornare ente", "ERRORE AGGIORNAMENTO ENTE", "Impossibile aggiornare ente. Ti invitiamo a riprovare più tardi")
	,EN14("Errore Impossibile modificare ente gestore programma", "ERRORE CODICE FISCALE GIÀ IN USO", "Il nuovo codice fiscale inserito risulta associato a un altro ente. Ti invitiamo a verificarne la correttezza")
	,EN15("Errore Impossibile modificare ente gestore progetto", "ERRORE MODIFICA ENTE", "Il codice fiscale inserito risulta appartenere già ad un altro ente")
	,EN16("Errore Impossibile cancellare ente partner per progetto", "RIMOZIONE NON RIUSCITA", "Ti invitiamo a riprovare più tardi. Se l'errore persiste, contatta il supporto")
	,EN17("Errore Impossibile cancellare ente gestore programma per programma", "RIMOZIONE NON RIUSCITA", "Ti invitiamo a riprovare più tardi. Se l'errore persiste, contatta il supporto")
	,EN18("Errore Impossibile cancellare ente gestore progetto per progetto", "RIMOZIONE NON RIUSCITA", "Ti invitiamo a riprovare più tardi. Se l'errore persiste, contatta il supporto")
	,EN19("Errore Impossibile terminare ente gestore programma per programma", "RIMOZIONE NON RIUSCITA", "Ti invitiamo a riprovare più tardi. Se l'errore persiste, contatta il supporto")
	,EN20("Errore Impossibile terminare ente gestore progetto per progetto", "RIMOZIONE NON RIUSCITA", "Ti invitiamo a riprovare più tardi. Se l'errore persiste, contatta il supporto")
	,EN21("Errore Impossibile terminare ente partner per progetto", "RIMOZIONE NON RIUSCITA", "Ti invitiamo a riprovare più tardi. Se l'errore persiste, contatta il supporto")
	,EN22("Errore Impossibile terminare referente/delegato gestore programma", "RIMOZIONE NON CONSENTITA", "Il referente/delegato non può essere rimosso, perché è l'unico attivo sul programma")
	,EN23("Errore Impossibile terminare referente/delegato gestore progetto", "RIMOZIONE NON CONSENTITA", "Il referente/delegato non può essere rimosso, perché è l'unico attivo sul progetto")
	,EN24("Errore Ente partner non presente per idEnte idProgetto indicati", "ERRORE ENTE NON PRESENTE", "Errore Ente partner non presente sul sistema. Controlla la correttezza dei dati inseriti")
	,EN25("Errore Ente con stesso nome già esistente", "NOME ENTE GIÀ IN USO", "Il nome inserito risulta associato a un altro ente. Inserisci un nome ente differente")
	,EN26("Errore L'ente risulta essere già associato al progetto come ente gestore", "ENTE GIÀ ASSOCIATO", "L'ente risulta essere già associato al progetto come ente gestore")
	,EN27("Errore L'ente risulta essere già associato al progetto come ente partner", "ENTE GIÀ ASSOCIATO", "L'ente risulta essere già associato al progetto come ente partner")
	
	,T01("Errore token non valido", "ERRORE RECUPERO QUESTIONARIO", "Impossibile recuperare questionario. Ti invitiamo a riprovare più tardi")
	,T02("Errore token scaduto", "ERRORE RECUPERO QUESTIONARIO", "Impossibile recuperare questionario. Ti invitiamo a riprovare più tardi")
	
	,P01("Errore creazione programma", "ID PROGRAMMA GIÀ IN USO", "L'ID inserito risulta associato a un altro programma. Ti invitiamo a verificarne la correttezza")
	,P02("Errore creazione programma. Questionario template default associato non esistente", "ERRORE CREAZIONE PROGRAMMA", "Impossibile creare programma. Questionario template non esistente")
	,P03("Errore impossibile terminare programma", "ERRORE TERMINAZIONE PROGRAMMA", "Impossibile terminare programma. Ti invitiamo a riprovare più tardi. Se l'errore persiste, contatta il supporto")
	,P04("Errore impossibile cancellare programma", "ERRORE CANCELLAZIONE PROGRAMMA", "Impossibile cancellare programma. Ti invitiamo a riprovare più tardi. Se l'errore persiste, contatta il supporto")
	,P05("Errore impossibile assegnare programma ad ente gestore", "ERRORE ASSEGNAZIONE PROGRAMMA", "Impossibile assegnare programma ad ente gestore. Ti invitiamo a riprovare più tardi. Se l'errore persiste, contatta il supporto")
	,P06("Errore impossibile aggiornare programma", "NUOVO ID PROGRAMMA GIÀ IN USO", "Il nuovo ID inserito risulta associato a un altro programma. Ti invitiamo a verificarne la correttezza")
	,P07("Errore impossibile associare questionario al programma", "ERRORE ASSOCIAZIONE QUESTIONARIO", "Impossibile associare questionario al programma")
	,P08("Errore export csv programmi", "ELENCO NON SCARICATO", "Non è stato possibile scaricare l'elenco programmi. Ti invitiamo a riprovare più tardi")
	
	,PR01("Errore creazione progetto", "ERRORE CREAZIONE PROGETTO", "Impossibile creare il progetto. Ti invitiamo a riprovare più tardi")
	,PR02("Errore impossibile cancellare progetto", "ERRORE CANCELLAZIONE PROGETTO", "Impossibile cancellare il progetto. Ti invitiamo a riprovare più tardi")
	,PR03("Errore impossibile terminare progetto", "ERRORE TERMINAZIONE PROGETTO", "Impossibile terminare il progetto. Ti invitiamo a riprovare più tardi")
	,PR04("Errore impossibile aggiornare progetto", "ERRORE MODIFICA PROGETTO", "Impossibile modificare il progetto. Ti invitiamo a riprovare più tardi")
	,PR05("Errore impossibile assegnare progetto ad ente gestore", "ERRORE ASSEGNAZIONE", "Impossibile assegnare progetto ad ente gestore. Ti invitiamo a riprovare più tardi")
	,PR06("Errore impossibile assegnare progetto ad al programma", "ERRORE ASSEGNAZIONE", "Impossibile assegnare progetto ad al programma. Ti invitiamo a riprovare più tardi")
	,PR07("Errore attivare progetto", "ERRORE ATTIVAZIONE PROGETTO", "Impossibile attivare il progetto. Ti invitiamo a riprovare più tardi")
	,PR08("Errore export csv progetti", "ELENCO NON SCARICATO", "Non è stato possibile scaricare l'elenco progetti. Ti invitiamo a riprovare più tardi")
	,PR09("Errore Impossibile Assegnare gestore progetto per il progetto. Unico Facilitatore o Volontario attivo sul progetto", "OPERAZIONE NON RIUSCITA", "Non è stato possibile aggiungere l'ente gestore al progetto. Ti invitiamo a riprovare più tardi. Se l'errore persiste, contatta il supporto")
	
	,A01("Devi avere almeno un ruolo assegnato per accedere a Facilita", "ACCESSO NON CONSENTITO", "Devi avere almeno un ruolo assegnato per accedere a Facilita")
	,A02("Errore tentativo accesso a risorsa non permesso", "ERRORE GENERICO", "Contenuto non consentito")
	,A03("Non si dispone dei permessi per compilare il questionario", "RUOLO SOSPESO SU FACILITA", "È possibile che il tuo ruolo sulla piattaforma Facilita non sia stato creato correttamente e, al momento, risulti in sospeso. Contatta il tuo referente per richiederne nuovamente la creazione e consertirti il regolare accesso alla piattaforma.")
	,A04("Sezionario q4 completamente mancante, almeno una risposta deve essere selezionata", "ERRORE COMPILAZIONE QUESTIONARIO", "Sezionario q4 completamente mancante, almeno una risposta deve essere selezionata")
	,A05("La sezione q4 e' stata compilata ma nessuna risposta e' stata selezionata", "ERRORE COMPILAZIONE QUESTIONARIO", "La sezione q4 e' stata compilata ma nessuna risposta e' stata selezionata")
	,A06("La data del servizio non rientra all'interno delle date di progetto", "ERRORE DATA SERVIZIO", "Inserisci una data compresa fra le date di inizio e fine progetto")
	// Errori del filtro di autorizzazione (RequestFilter): rispondono con HTTP 401
	,A07("Autenticazione non riuscita: impossibile leggere la richiesta", "ACCESSO NON RIUSCITO", "Non è stato possibile verificare la tua identità. Effettua nuovamente l'accesso.")
	,A08("Utente non autorizzato: il ruolo con cui si è profilato non risulta assegnato all'utente", "RUOLO NON VALIDO", "Il ruolo con cui stai operando non risulta associato al tuo utente. Effettua nuovamente l'accesso o contatta il tuo referente.")
	,A09("Utente non autorizzato: programma, progetto o ente non coerenti con il profilo scelto", "PROFILO NON VALIDO", "Con il profilo selezionato non risulti abilitato a operare nella sezione attuale.")
	,A10("Utente non autorizzato per l'endpoint richiesto", "OPERAZIONE NON CONSENTITA", "Il tuo ruolo non è abilitato a eseguire questa operazione.")

	,CM01("E' già in corso un inserimento dati", "IMPOSSIBILE AVVIARE INSERIMENTO DATI", "E' già in corso un inserimento dati")
	
	,M01("Configurazione minorenni non trovata", "ERRORE RECUPERO CONFIGURAZIONE", "Configurazione minorenni non trovata. Ti invitiamo a riprovare")
	,M02("Impossibile cancellare la configurazione minorenni poiché essa è abilitata", "ERRORE CANCELLAZIONE CONFIGURAZIONE", "Impossibile cancellare la configurazione minorenni poiché essa è abilitata")
	,M03("La data decorrenza non è compresa tra le date di inizio e fine del programma", "ERRORE INSERIMENTO/MODIFICA CONFIGURAZIONE", "La data decorrenza non è compresa tra le date di inizio e fine del programma")
	,M04("L'intervento inserito non è coerente con l'intervento del programma", "ERRORE INSERIMENTO/MODIFICA CONFIGURAZIONE", "L'intervento inserito non è coerente con l'intervento del programma")
	,M05("Configurazione minorenni già esistente per il programma", "ERRORE INSERIMENTO/MODIFICA CONFIGURAZIONE", "Configurazione minorenni già esistente per il programma")
	,ZD00("Errore generico Zendesk", "ERRORE INVIO TICKET", "Errore generico Zendesk. Ti invitiamo a riprovare")
	,ZD01("E' stato riscontrato un errore durante l'invio del ticket. Ti invitiamo a riprovare più tardi.", "ERRORE INVIO TICKET", "E' stato riscontrato un errore durante l'invio del ticket. Ti invitiamo a riprovare più tardi.")

	;
	
	/** Descrizione tecnica: usata nei messaggi delle eccezioni, nei log e nelle note dei CSV. NON mostrare cosi' com'e' all'utente. */
	private final String descrizioneErrore;
	/** Titolo da mostrare all'utente (vuoto = il client usa un titolo di default). */
	private final String titolo;
	/** Messaggio orientato all'utente finale, restituito al client nella response di errore. */
	private final String messaggioUtente;

	private CodiceErroreEnum(String descrizioneErrore, String titolo, String messaggioUtente) {
		this.descrizioneErrore = descrizioneErrore;
		this.titolo = titolo;
		this.messaggioUtente = messaggioUtente;
	}
}
