package com.mora.sdmg_ConTemperatura.controller;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mora.sdmg_ConTemperatura.model.Temperatura;
import com.mora.sdmg_ConTemperatura.service.TemperaturaService;

@RestController
@RequestMapping("/temperatura")

public class TemperaturaController {
	 private final TemperaturaService service;

	    public TemperaturaController(TemperaturaService service) {
	        this.service = service;
	    }
	
	@PostMapping("/convertir")
	public double convertir(@RequestBody Temperatura temp) {
		return service.fahrenheit(temp.getGrados());
	}
}
