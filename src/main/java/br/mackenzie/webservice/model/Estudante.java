package br.mackenzie.webservice.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;


public class Estudante {

    private Long id;

    private String nome;

    private String email;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate nascimento;

    private int anoIngresso;

    
    public Estudante() {}

    public Estudante(Long id, String nome, String email, LocalDate nascimento, int anoIngresso) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.nascimento = nascimento;
        this.anoIngresso = anoIngresso;
    }

    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public LocalDate getNascimento() { return nascimento; }
    public void setNascimento(LocalDate nascimento) { this.nascimento = nascimento; }

    public int getAnoIngresso() { return anoIngresso; }
    public void setAnoIngresso(int anoIngresso) { this.anoIngresso = anoIngresso; }
}
