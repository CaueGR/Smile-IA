package com.smileia.project.services;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.opencsv.CSVReader;
import com.smileia.project.entities.Patient;
import com.smileia.project.repositories.PatientRepository;

@Service
public class PatientService {

    @Autowired
    private PatientRepository repository;
    

    private static final String CSV_URL = "https://docs.google.com/spreadsheets/d/e/2PACX-1vTTSxiUwGTPO9uLMrl15IK5CcEYebhmcvcIPMx8F9LhKyV98I1nC0gj4I6fILRdJkrKOzR-M5pmXj-W/pub?gid=1406447142&single=true&output=csv"; 

    // 1. Método para upload manual 
    public List<Patient> savePatientsFromCsv(MultipartFile file) {
        try {
            return processarCsv(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8));
        } catch (Exception e) {
            throw new RuntimeException("Erro ao processar arquivo manual: " + e.getMessage());
        }
    }

    // 2. Método Automático 
    @Scheduled(fixedRate = 60000)
    public void syncDataFromGoogleSheets() {
        System.out.println("--- ⏳ VERIFICANDO NOVOS PACIENTES NO GOOGLE FORMS... ---");
        try {
            URL url = new URL(CSV_URL);
            InputStream inputStream = url.openStream();
            
        
            List<Patient> novos = processarCsv(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
            
            if (!novos.isEmpty()) {
                System.out.println("--- ✅ " + novos.size() + " NOVOS PACIENTES IMPORTADOS! ---");
            } else {
                System.out.println("--- 💤 NENHUM PACIENTE NOVO ENCONTRADO. ---");
            }
            
        } catch (Exception e) {
            System.err.println("❌ Erro na sincronização automática: " + e.getMessage());
        }
    }

    // 3. (Lê, Converte e Filtra Duplicados)
    private List<Patient> processarCsv(InputStreamReader inputStreamReader) {
        List<Patient> savedPatients = new ArrayList<>();
        
        try (CSVReader reader = new CSVReader(inputStreamReader)) {
            List<String[]> linhas = reader.readAll();
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

           
            for (int i = 1; i < linhas.size(); i++) {
                String[] col = linhas.get(i);
                
                if (col.length < 2) continue; 

                String cpfAtual = col[3];

                // --- PROTEÇÃO CONTRA DUPLICATA ---
                if (repository.existsByCpf(cpfAtual)) {
                    // Se já existe, apenas ignora e vai para o próximo
                     System.out.println("Paciente duplicado ignorado: " + col[1]);
                    continue; 
                }

                // Se chegou aqui, é um paciente novo!
                Patient p = new Patient();
                
                // Mapeamento
                p.setNome(col[1]); 

                if (col[2] != null && !col[2].isBlank()) {
                    try {
                        p.setDataNascimento(LocalDate.parse(col[2], fmt));
                    } catch (Exception e) {
                        // Data inválida fica null
                    }
                }

                p.setCpf(cpfAtual);
                p.setSexo(col[4]);
                p.setNacionalidade(col[5]);
                p.setEndereco(col[6]);
                p.setTelefone(col[7]);
                p.setEmail(col[8]);
                p.setMotivoConsulta(col[9]);
                p.setTipoConsulta(col[10]);

                // Horários
                List<String> preferencias = new ArrayList<>();
                if (hasText(col, 11)) preferencias.add("Seg: " + col[11]);
                if (hasText(col, 12)) preferencias.add("Ter: " + col[12]);
                if (hasText(col, 13)) preferencias.add("Qua: " + col[13]);
                if (hasText(col, 14)) preferencias.add("Qui: " + col[14]);
                if (hasText(col, 15)) preferencias.add("Sex: " + col[15]);
                p.setPreferenciaHorario(String.join(" | ", preferencias));

                p.setGestante(col[16]);
                p.setSemanasGestacao(getSafe(col, 17));
                p.setProblemasSaude(getSafe(col, 18));
                p.setAlergias(getSafe(col, 19));
                p.setMedicamentos(getSafe(col, 20));

                // Salva individualmente para garantir que entrou na lista de retorno
                repository.save(p);
                savedPatients.add(p);
            }
            
            return savedPatients;

        } catch (Exception e) {
            throw new RuntimeException("Erro ao ler CSV: " + e.getMessage());
        }
    }

    private boolean hasText(String[] col, int index) {
        return col.length > index && col[index] != null && !col[index].isBlank();
    }
    
    private String getSafe(String[] col, int index) {
        return (col.length > index) ? col[index] : "";
    }
}