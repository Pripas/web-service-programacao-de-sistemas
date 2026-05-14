package br.mackenzie.webservice.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

/*
 * ============================================================
 *  MODEL: Estudante
 * ============================================================
 *
 * Representa um estudante cadastrado no sistema.
 *
 * Campos:
 *   id           → identificador único
 *   nome         → nome completo do estudante
 *   email        → e-mail de contato
 *   nascimento   → data de nascimento (formato: yyyy-MM-dd)
 *   anoIngresso  → ano em que o estudante ingressou no curso
 *
 * Sobre o tipo LocalDate:
 *   LocalDate é uma classe Java moderna (Java 8+) para trabalhar
 *   com datas sem hora. É mais segura que a antiga java.util.Date.
 *
 * @JsonFormat
 *   Diz ao Spring como formatar a data quando ela for convertida
 *   para/de JSON. O padrão "yyyy-MM-dd" significa: ano-mês-dia.
 *   Exemplo: "2002-03-15"
 * ============================================================
 */
public class Estudante {

    // Identificador único do estudante
    private Long id;

    // Nome completo
    private String nome;

    // E-mail pessoal ou acadêmico
    private String email;

    // Data de nascimento — @JsonFormat garante o formato correto no JSON
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate nascimento;

    // Ano em que o estudante ingressou no curso
    private int anoIngresso;

    // --------------------------------------------------------
    // Construtores
    // --------------------------------------------------------

    // Construtor vazio — obrigatório para o Spring conseguir criar o objeto
    public Estudante() {}

    // Construtor completo — usado para pré-carregar os dados iniciais
    public Estudante(Long id, String nome, String email, LocalDate nascimento, int anoIngresso) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.nascimento = nascimento;
        this.anoIngresso = anoIngresso;
    }

    // --------------------------------------------------------
    // Getters e Setters
    // --------------------------------------------------------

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
