package com.mora.sdmg_ConTemperatura.service;

import org.springframework.stereotype.Service;

@Service
public class TemperaturaService {
	public double fahrenheit(double celsius) {
		return (celsius * 9/5) +32;
	}
}
