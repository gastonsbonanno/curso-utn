package com.utn.curso_utn.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class DolarAPIService {

	private final RestTemplate restTemplate;

	public DolarAPIService(RestTemplate restTemplate) {
		this.restTemplate = restTemplate;
	}

	public String obtenerDolarOficial(){
		String url = "https://dolarapi.com/v1/dolares/oficial";
		return restTemplate.getForObject(url, String.class);
	}

}

