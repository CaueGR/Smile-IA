package com.smileia.project.config;

import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.core.io.ClassPathResource;

import com.opencsv.CSVReader;
import com.smileia.project.entities.Patient;
import com.smileia.project.repositories.PatientRepository;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

    @Autowired
    private PatientRepository patientRepository;

    @Override
    public void run(String... args) throws Exception {

        // Usei StandardCharsets.UTF_8 para garantir que acentos (ão, é) não fiquem bugados
        try (CSVReader reader = new CSVReader(new InputStreamReader(
                new ClassPathResource("dados.csv").getInputStream(), StandardCharsets.UTF_8))) {

            List<String[]> linhas = reader.readAll();

            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

            for (int i = 1; i < linhas.size(); i++) {
                String[] col = linhas.get(i);

                // Verificação de segurança para linhas vazias
                if (col.length < 2) continue;

                Patient p = new Patient();

                // --- Mapeamento Direto ---
                // col[0] é o Carimbo de data/hora 
                p.setNome(col[1]); 

                // Conversão de Data
                if (col[2] != null && !col[2].isBlank()) {
                    try {
                        p.setDataNascimento(LocalDate.parse(col[2], fmt));
                    } catch (Exception e) {
                        System.err.println("Erro ao converter data: " + col[2]);
                    }
                }

                p.setCpf(col[3]);
                p.setSexo(col[4]); 
                p.setNacionalidade(col[5]);
                p.setEndereco(col[6]);
                p.setTelefone(col[7]); 
                p.setEmail(col[8]);
                p.setMotivoConsulta(col[9]);
                p.setTipoConsulta(col[10]);

                // --- Juntar os dias da semana ---
                List<String> preferencias = new ArrayList<>();
                if (hasText(col, 11)) preferencias.add("Seg: " + col[11]);
                if (hasText(col, 12)) preferencias.add("Ter: " + col[12]);
                if (hasText(col, 13)) preferencias.add("Qua: " + col[13]);
                if (hasText(col, 14)) preferencias.add("Qui: " + col[14]);
                if (hasText(col, 15)) preferencias.add("Sex: " + col[15]);
                
                // Salva como string única 
                p.setPreferenciaHorario(String.join(" | ", preferencias));

                // --- Restante dos dados ---
                p.setGestante(col[16]);
                p.setSemanasGestacao(col.length > 17 ? col[17] : ""); // Proteção caso coluna não exista
                p.setProblemasSaude(col.length > 18 ? col[18] : "");
                p.setAlergias(col.length > 19 ? col[19] : "");
                p.setMedicamentos(col.length > 20 ? col[20] : "");

                patientRepository.save(p);
            }
            
            System.out.println("------------------------------------------------");
            System.out.println("IMPORTAÇÃO CONCLUÍDA! Total importado: " + patientRepository.count());
            System.out.println("------------------------------------------------");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    // Método auxiliar para evitar NullPointerException se a coluna estiver vazia
    private boolean hasText(String[] col, int index) {
        return col.length > index && col[index] != null && !col[index].isBlank();
    }
}
