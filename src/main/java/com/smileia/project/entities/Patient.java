package com.smileia.project.entities;
import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate; 

@Entity
@Table(name = "tb_paciente")

public class Patient implements Serializable {

	private static final long serialVersionUID = 1L;

		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    // --- DADOS PESSOAIS ---
	    private String nome;
	    
	    @Column(name = "data_nascimento")
	    private LocalDate dataNascimento; 
	    
	    @Column(unique = true) 
	    private String cpf; // identificador único
	    
	    private String sexo;
	    private String nacionalidade;
	    private String endereco;
	    private String telefone;
	    private String email;

		// --- INFORMAÇÕES DA CONSULTA ---
	    @Column(name = "motivo_consulta", length = 500) 
	    private String motivoConsulta;
	    
	    @Column(name = "tipo_consulta")
	    private String tipoConsulta;
	    
	    @Column(name = "preferencia_horario")
	    private String preferenciaHorario; // O texto livre sobre dia/período

	    // --- HISTÓRICO DE SAÚDE ---
	    private String gestante; 
	    
	    @Column(name = "semanas_gestacao")
	    private String semanasGestacao; // String é mais seguro caso venha texto junto (ex: "12 semanas")

	    @Column(name = "problemas_saude", length = 1000) 
	    private String problemasSaude; 

	    @Column(length = 500)
	    private String alergias;

	    @Column(length = 500)
	    private String medicamentos;
	    public Patient(Long id, String nome, LocalDate dataNascimento, String cpf, String sexo, String nacionalidade,
				String endereco, String telefone, String email, String motivoConsulta, String tipoConsulta,
				String preferenciaHorario, String gestante, String semanasGestacao, String problemasSaude,
				String alergias, String medicamentos) {
			super();
			this.id = id;
			this.nome = nome;
			this.dataNascimento = dataNascimento;
			this.cpf = cpf;
			this.sexo = sexo;
			this.nacionalidade = nacionalidade;
			this.endereco = endereco;
			this.telefone = telefone;
			this.email = email;
			this.motivoConsulta = motivoConsulta;
			this.tipoConsulta = tipoConsulta;
			this.preferenciaHorario = preferenciaHorario;
			this.gestante = gestante;
			this.semanasGestacao = semanasGestacao;
			this.problemasSaude = problemasSaude;
			this.alergias = alergias;
			this.medicamentos = medicamentos;
		}

		public Patient() {
			super();
			// TODO Auto-generated constructor stub
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getNome() {
			return nome;
		}

		public void setNome(String nome) {
			this.nome = nome;
		}

		public LocalDate getDataNascimento() {
			return dataNascimento;
		}

		public void setDataNascimento(LocalDate dataNascimento) {
			this.dataNascimento = dataNascimento;
		}

		public String getCpf() {
			return cpf;
		}

		public void setCpf(String cpf) {
			this.cpf = cpf;
		}

		public String getSexo() {
			return sexo;
		}

		public void setSexo(String sexo) {
			this.sexo = sexo;
		}

		public String getNacionalidade() {
			return nacionalidade;
		}

		public void setNacionalidade(String nacionalidade) {
			this.nacionalidade = nacionalidade;
		}

		public String getEndereco() {
			return endereco;
		}

		public void setEndereco(String endereco) {
			this.endereco = endereco;
		}

		public String getTelefone() {
			return telefone;
		}

		public void setTelefone(String telefone) {
			this.telefone = telefone;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getMotivoConsulta() {
			return motivoConsulta;
		}

		public void setMotivoConsulta(String motivoConsulta) {
			this.motivoConsulta = motivoConsulta;
		}

		public String getTipoConsulta() {
			return tipoConsulta;
		}

		public void setTipoConsulta(String tipoConsulta) {
			this.tipoConsulta = tipoConsulta;
		}

		public String getPreferenciaHorario() {
			return preferenciaHorario;
		}

		public void setPreferenciaHorario(String preferenciaHorario) {
			this.preferenciaHorario = preferenciaHorario;
		}

		public String getGestante() {
			return gestante;
		}

		public void setGestante(String gestante) {
			this.gestante = gestante;
		}

		public String getSemanasGestacao() {
			return semanasGestacao;
		}

		public void setSemanasGestacao(String semanasGestacao) {
			this.semanasGestacao = semanasGestacao;
		}

		public String getProblemasSaude() {
			return problemasSaude;
		}

		public void setProblemasSaude(String problemasSaude) {
			this.problemasSaude = problemasSaude;
		}

		public String getAlergias() {
			return alergias;
		}

		public void setAlergias(String alergias) {
			this.alergias = alergias;
		}

		public String getMedicamentos() {
			return medicamentos;
		}

		public void setMedicamentos(String medicamentos) {
			this.medicamentos = medicamentos;
		}

		public static long getSerialversionuid() {
			return serialVersionUID;
		}
		
	}


