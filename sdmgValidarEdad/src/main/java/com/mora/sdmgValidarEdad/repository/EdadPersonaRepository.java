package com.mora.sdmgValidarEdad.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.mora.sdmgValidarEdad.model.EdadPersona;

@Repository
public class EdadPersonaRepository {

	private List<EdadPersona> listaEdPer = new ArrayList<>();

	public EdadPersonaRepository() {
	} 
	
	public List<EdadPersona> findAll(){
		return listaEdPer;
	}
	
	public void save(EdadPersona ed) {
		listaEdPer.add(ed);
	}
}
