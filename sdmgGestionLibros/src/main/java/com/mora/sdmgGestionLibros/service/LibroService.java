package com.mora.sdmgGestionLibros.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mora.sdmgGestionLibros.model.Libro;
import com.mora.sdmgGestionLibros.repository.LibroRepository;

@Service
public class LibroService {

	private final LibroRepository repoLib;

	public LibroService(LibroRepository repoLib) {
		this.repoLib = repoLib;
	}
	
	public List<Libro> listaLibros(){
		return repoLib.findAll();
	}
	
	public void guardarLib(Libro lib) {
		repoLib.save(lib);
	}
	
	public List<Libro> buscarAutor(String nom){
		List<Libro> existe = repoLib.findAll().stream().filter(u -> nom.equals(u.getAutor())).toList();
		return existe;
	}
}
