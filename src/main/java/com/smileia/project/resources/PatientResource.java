package com.smileia.project.resources;
import java.util.Arrays;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smileia.project.entities.Patient;

@RestController
@RequestMapping(value = "/pacientes")
public class PatientResource {
	
	@GetMapping
	public ResponseEntity<List<Patient>> findAll() {
		Patient p1 = new Patient();
	    p1.setId(1L);
	    p1.setNome("Maria Teste");
	    p1.setCpf("123.456.789-00");
	    
	  
	    List<Patient> lista = Arrays.asList(p1);
	    
	    return ResponseEntity.ok().body(lista);
	}
}


	
	
	
	
	


