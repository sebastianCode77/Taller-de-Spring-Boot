package com.mora.sdmg_Calculadora.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mora.sdmg_Calculadora.model.Calculadora;
import com.mora.sdmg_Calculadora.service.CalculadoraService;

@RestController
@RequestMapping("/calculadora")
public class CalculadoraController {
	 @Autowired
	    private CalculadoraService service;

	    @PostMapping("/sumar")
	    public double sumar(@RequestBody Calculadora cal) {
	        return service.sumar(cal.getA(), cal.getB());
	    }

	    @PostMapping("/restar")
	    public double restar(@RequestBody Calculadora cal) {
	        return service.restar(cal.getA(), cal.getB());
	    }

	    @PostMapping("/multiplicar")
	    public double multiplicar(@RequestBody Calculadora cal) {
	        return service.multiplicar(cal.getA(), cal.getB());
	    }

	    @PostMapping("/dividir")
	    public double dividir(@RequestBody Calculadora cal) {
	        return service.dividir(cal.getA(), cal.getB());
	    }
}
