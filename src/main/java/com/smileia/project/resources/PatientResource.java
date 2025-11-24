package com.smileia.project.resources;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smileia.project.entities.Patient;
import com.smileia.project.repositories.PatientRepository;

@RestController
@RequestMapping(value = "/pacientes")
public class PatientResource {

	@Autowired
	private PatientRepository repository;
	
	// Endpoint para buscar TODOS 
	@GetMapping
	public ResponseEntity<List<Patient>> findAll() {
		List<Patient> list = repository.findAll();
		return ResponseEntity.ok().body(list);
	}
	
	// --- ENDPOINT: Buscar por ID ---
	@GetMapping(value = "/{id}")
	public ResponseEntity<Patient> findById(@PathVariable Long id) {
		
		Optional<Patient> obj = repository.findById(id);
		
		// Verificação
		if (obj.isPresent()) {

			return ResponseEntity.ok().body(obj.get());
		} else {

			return ResponseEntity.notFound().build();
		}
	}
}