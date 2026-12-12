package it.pa.repdgt.shared;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;

import it.pa.repdgt.shared.exception.CodiceErroreEnum;
import it.pa.repdgt.shared.exception.ErrorResponseBuilder;
import it.pa.repdgt.shared.service.PermessoApiService;
import it.pa.repdgt.shared.service.PermessoService;
import it.pa.repdgt.shared.service.RuoloService;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@Profile("dev")
public class RequestFilter implements Filter {
	private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

	@Autowired
	@Qualifier(value = "ruoloServiceFiltro")
	private RuoloService ruoloService;
	@Autowired
	@Qualifier(value = "permessoServiceFiltro")
	private PermessoService permessoService;
	@Autowired
	private PermessoApiService permessiApiService;
	@Autowired
	private FilterUtil filterUtil;

	@Override
	public void init(FilterConfig filterConfig) throws ServletException {
		log.debug("Filter - init");
	}

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		RequestWrapper wrappedRequest = null;
		HttpServletResponse responseHttp = ((HttpServletResponse) response);
		try {
			wrappedRequest = new RequestWrapper((HttpServletRequest) request);
		} catch (Exception ex) {
			log.error("{}", ex);
			rifiutaRichiesta(responseHttp, CodiceErroreEnum.A07, "AUTH ERROR");
			return;
		}

		final String codiceFiscaleUtenteLoggato = wrappedRequest.getCodiceFiscale();
		final String codiceRuoloUtenteLoggato   = wrappedRequest.getCodiceRuolo();
		final String bodyRequest   = wrappedRequest.getBody();

		String metodoHttp = ((HttpServletRequest) request).getMethod();
		String endpoint = ((HttpServletRequest) request).getServletPath();
		/*
		 * chiamate ad API che non hanno bisogno del controllo dei permessi
		 */
		if(FilterUtil.isEndpointNotChecked(endpoint) 
				/* per risolvere il problema di mysql "Error Code: 3699. Timeout exceeded in regular expression match."
				 * per gli endpoint /servizio/cittadino/questionarioCompilato/.../anonimo che non hanno CF per login
				 */
				|| FilterUtil.isEndpointQuestionarioCompilatoAnonimo(endpoint)
				|| FilterUtil.isEndpointSwagger(endpoint)) {
			chain.doFilter(wrappedRequest, response);
		} else {
			// verifico se l'utente loggato possiede il ruolo con cui si è profilato
			boolean hasRuoloUtente = this.ruoloService
					.getRuoliByCodiceFiscaleUtente(codiceFiscaleUtenteLoggato)
					.stream()
					.anyMatch(codiceRuolo -> codiceRuolo.equalsIgnoreCase(codiceRuoloUtenteLoggato));

			if(!hasRuoloUtente) {
				rifiutaRichiesta(responseHttp, CodiceErroreEnum.A08, "Utente Non Autorizzato");
			} else {
				/*
				 * controllo per vedere se idProgramma/idProgetto/idEnte sono coerenti con utente e ruolo che chiama API
				 */
				if(bodyRequest != null 
						&& !"".equals(bodyRequest.trim())
						&& !filterUtil.verificaSceltaProfilo(codiceFiscaleUtenteLoggato, codiceRuoloUtenteLoggato, bodyRequest )
						) {
					rifiutaRichiesta(responseHttp, CodiceErroreEnum.A09, "Utente Non Autorizzato");
				}else {
					/*
					 * le seguenti api non hanno bisogno del controllo dei codici permesso
					 */
					if(endpoint.contains(FilterUtil.VERIFICA_PROFILO_BASE_URI) || endpoint.contains("/utente/listaUtenti")) {
						chain.doFilter(wrappedRequest, response);
					} else {
						/*
						 * verifica se il profilo dell'utente loggato è abilitato (codici permesso) a poter chiamare quella particolare api
						 */
						List<String> codiciPermessoPerApi;
						if(FilterUtil.isEndpointQuestionarioCompilato(endpoint)) {
							/* per risolvere il problema di mysql "Error Code: 3699. Timeout exceeded in regular expression match."
							 * per l'endpoint /servizio/cittadino/questionarioCompilato/{idQuestionario}/compila
							 */
							codiciPermessoPerApi = Arrays.asList("wrt.quest.citt.serv");	
						}else {
							codiciPermessoPerApi = this.permessiApiService.getCodiciPermessiApiByMetodoHttpAndPath(metodoHttp, endpoint);						
						}
						List<String> codiciPermessoUtenteLoggato = this.permessoService.getCodiciPermessoByUtenteLoggato(codiceFiscaleUtenteLoggato, codiceRuoloUtenteLoggato);

						boolean isUtenteAbilitatoPerApi = false;
						for(String codiciPermesso: codiciPermessoPerApi) {
							if(codiciPermessoUtenteLoggato.contains(codiciPermesso)) {
								isUtenteAbilitatoPerApi = true;
								break;
							}
						}

						if(!isUtenteAbilitatoPerApi) {
							rifiutaRichiesta(responseHttp, CodiceErroreEnum.A10, String.format("Utente Non Autorizzato per endpoint: %s %s", metodoHttp, endpoint));
						}else {
							chain.doFilter(wrappedRequest, response);
						}
					}
				}
			}
		}
	}

	/**
	 * Rifiuta la richiesta con HTTP 401 e lo stesso body JSON degli altri errori di business
	 * (errorCode, message, titolo, messaggioUtente, traceId). Il filtro viene eseguito prima di
	 * Spring MVC, quindi il body non puo' essere prodotto dall'ApplicationExceptionHandler.
	 * Lo status resta 401: il frontend lo usa per forzare il logout.
	 */
	private void rifiutaRichiesta(HttpServletResponse response, CodiceErroreEnum codice, String dettaglio) throws IOException {
		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		response.setContentType("application/json");
		response.setCharacterEncoding("UTF-8");
		OBJECT_MAPPER.writeValue(response.getWriter(), ErrorResponseBuilder.buildBusiness(dettaglio, codice.toString(), response));
	}

	@Override
	public void destroy() {
		log.debug("Filter - destroy");
	}
}