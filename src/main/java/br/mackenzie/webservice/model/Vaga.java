package br.mackenzie.webservice.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;

/*
 * ============================================================
 *  MODEL: Vaga
 * ============================================================
 *
 * Representa uma vaga de emprego cadastrada por uma empresa.
 *
 * Campos:
 *   id          → identificador único da vaga
 *   titulo      → título/cargo da vaga
 *   descricao   → descrição detalhada das responsabilidades
 *   publicacao  → data em que a vaga foi publicada
 *   ativo       → se a vaga ainda está aberta (true) ou encerrada (false)
 *   idEmpresa   → referência à empresa que publicou a vaga
 *                 (funciona como uma "chave estrangeira" em memória)
 *
 * Relacionamento com Empresa:
 *   Em vez de armazenar o objeto Empresa inteiro dentro de Vaga,
 *   guardamos apenas o idEmpresa. Isso é mais eficiente e segue o
 *   padrão REST de recursos independentes.
 * ============================================================
 */
public class Vaga {

    // Identificador único da vaga
    private Long id;

    // Título do cargo (ex: "Desenvolvedor Java")
    private String titulo;

    // Descrição das atividades e requisitos
    private String descricao;

    // Data de publicação da vaga
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate publicacao;

    // true = vaga aberta / false = vaga encerrada
    private boolean ativo;

    // ID da empresa que publicou esta vaga (referência/chave estrangeira)
    private Long idEmpresa;

    // --------------------------------------------------------
    // Construtores
    // --------------------------------------------------------

    // Construtor vazio — necessário para o Spring criar o objeto via JSON
    public Vaga() {}

    // Construtor completo — usado ao pré-carregar os dados iniciais
    public Vaga(Long id, String titulo, String descricao, LocalDate publicacao,
                boolean ativo, Long idEmpresa) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.publicacao = publicacao;
        this.ativo = ativo;
        this.idEmpresa = idEmpresa;
    }

    // --------------------------------------------------------
    // Getters e Setters
    // --------------------------------------------------------

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public LocalDate getPublicacao() { return publicacao; }
    public void setPublicacao(LocalDate publicacao) { this.publicacao = publicacao; }

    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }

    public Long getIdEmpresa() { return idEmpresa; }
    public void setIdEmpresa(Long idEmpresa) { this.idEmpresa = idEmpresa; }
}
