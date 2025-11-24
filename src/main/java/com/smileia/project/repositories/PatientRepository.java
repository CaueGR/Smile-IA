package com.smileia.project.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.smileia.project.entities.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long>{
	
	boolean existsByCpf(String cpf);
	
	Patient findByCpf(String cpf);
}
