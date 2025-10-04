package br.edu.infnet.task_detail_api.model.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.edu.infnet.task_detail_api.model.domain.Feriado;
import br.edu.infnet.task_detail_api.model.service.FeriadoService;

@RestController
@RequestMapping("/api/feriado")
public class FeriadoController {

	private final FeriadoService feriadoService;
	
	public FeriadoController(FeriadoService feriadoService) {
		this.feriadoService = feriadoService;
	}
	
	@GetMapping("/{ano}")
	public ResponseEntity<List<Feriado>> obterPorAnoFeriado(@PathVariable("ano") String ano) {
		
		List<Feriado> feriados = feriadoService.obterPorAnoFeriado(ano);
		
		if(feriados.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
		
		return ResponseEntity.ok(feriados);
	}
	
	@GetMapping("/{ano}/{date}")
	public ResponseEntity<Feriado> obterPorDataFeriado(@PathVariable("ano") String ano,@PathVariable("date") String date) {
		Feriado feriado = feriadoService.obterPorDataFeriado(ano,date);
		
		if(feriado == null) {
			return ResponseEntity.noContent().build();
		}
		
		return ResponseEntity.ok(feriado);
	}
}