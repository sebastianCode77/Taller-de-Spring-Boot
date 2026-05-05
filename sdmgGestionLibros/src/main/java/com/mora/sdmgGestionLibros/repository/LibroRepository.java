package com.mora.sdmgGestionLibros.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.mora.sdmgGestionLibros.model.Libro;

@Repository
public class LibroRepository {

	List<Libro> listaLib = new ArrayList<>();

	public LibroRepository() {
	}
	
	public List<Libro> findAll(){
		return listaLib;
	}
	
	public void save(Libro lib) {
		listaLib.add(lib);
	}
}
