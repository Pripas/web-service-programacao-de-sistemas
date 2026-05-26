package br.mackenzie.webservice.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDate;


public class Vaga {

    private Long id;

    private String titulo;

    private String descricao;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate publicacao;

    private boolean ativo;

    private Long idEmpresa;

   
    public Vaga() {}

    public Vaga(Long id, String titulo, String descricao, LocalDate publicacao,
                boolean ativo, Long idEmpresa) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.publicacao = publicacao;
        this.ativo = ativo;
        this.idEmpresa = idEmpresa;
    }

    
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
