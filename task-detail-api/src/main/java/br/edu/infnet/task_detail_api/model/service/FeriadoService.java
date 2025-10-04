package br.edu.infnet.task_detail_api.model.service;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import br.edu.infnet.task_detail_api.model.clients.BrasilAPIFeriadosFeignClient;
import br.edu.infnet.task_detail_api.model.domain.Feriado;

@Service
public class FeriadoService {

	private final BrasilAPIFeriadosFeignClient brasilAPIFeriadosFeignClient;
	
	public FeriadoService(BrasilAPIFeriadosFeignClient brasilAPIFeriadosFeignClient) {
		this.brasilAPIFeriadosFeignClient = brasilAPIFeriadosFeignClient;
	}
	

	
	public List<Feriado> obterPorAnoFeriado(String ano) {
	    if (ano == null || ano.isBlank()) {
	        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ano não pode ser nulo ou vazio.");
	    }

	    if (ano.length()!=4) {
	        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ano inválido! Deve conter exatamente 4 dígitos numéricos.");
	    }

	    int anoInt = Integer.parseInt(ano);
	    if (anoInt < 1900 || anoInt > 2199) {
	        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ano inválido! Deve ser entre 1900 e 2199.");
	    }
		
		List<Feriado> feriados = brasilAPIFeriadosFeignClient.obterPorAnoFeriado(ano);
		
		if ( feriados.isEmpty()) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Valor digitado: " +ano+ " Ano inválido! Deve ser superior a 1900 e inferior a 2199");
		}
		return feriados;
	}
	public Feriado obterPorDataFeriado(String ano, String data) {
		
	    if (ano == null || ano.isBlank()) {
	        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ano não pode ser nulo ou vazio.");
	    }

	    if (ano.length()!=4) {
	        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ano inválido! Deve conter exatamente 4 dígitos numéricos.");
	    }

	    int anoInt = Integer.parseInt(ano);
	    if (anoInt < 1900 || anoInt > 2199) {
	        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ano inválido! Deve ser entre 1900 e 2199.");
	    }

	    if (data == null || data.isBlank()) {
	        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Data não pode ser nula ou vazia.");
	    }

	    if (data.length()!=10) {
	        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Data inválida! Formato esperado: yyyy-MM-dd.");
	    }
	    
		List<Feriado> feriados = brasilAPIFeriadosFeignClient.obterPorAnoFeriado(ano);
		Feriado feriadoResposta = null;
		for(Feriado f : feriados) {
			if(f.getDate().equals(data)) {
				feriadoResposta = f;
				break;
			}
		}
		return feriadoResposta;
	}

}

