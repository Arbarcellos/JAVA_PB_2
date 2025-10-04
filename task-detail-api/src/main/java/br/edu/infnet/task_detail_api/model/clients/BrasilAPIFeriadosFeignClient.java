package br.edu.infnet.task_detail_api.model.clients;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import br.edu.infnet.task_detail_api.model.domain.Feriado;

@FeignClient(name = "brasilAPIFeriadosFeignClient", url = "${brasilapi.url}")
public interface BrasilAPIFeriadosFeignClient {

	
	@GetMapping("/{ano}")
	List<Feriado> obterPorAnoFeriado(@PathVariable("ano") String ano);
	
	
}

