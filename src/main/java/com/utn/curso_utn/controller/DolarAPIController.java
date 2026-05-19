package com.utn.curso_utn.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.utn.curso_utn.service.DolarAPIService;

@RestController
public class DolarAPIController {

	private final DolarAPIService dolarAPIService;

	public DolarAPIController(DolarAPIService dolarAPIService) {
		this.dolarAPIService = dolarAPIService;
	}

	@GetMapping("/dolar")
	public String obtenerDolar() {
		return dolarAPIService.obtenerDolarOficial();
	}

}


