package com.mora.sdmgSaludo.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.mora.sdmgSaludo.model.Persona;


@Repository
public class PersonaRepository {

	private List<Persona> lista = new ArrayList<>();

	public PersonaRepository() {
	}
	
	public List<Persona> findAll(){
		return lista;
	}
	
	public void save(Persona p) {
		lista.add(p);
	}
}