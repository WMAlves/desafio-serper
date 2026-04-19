package com.meuprojeto.desafio_serper.model;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;
@Entity //diz ao Hibernate que esta classe é uma tabela no banco
@Table(name = "tb_pesquisa") // Define o nome da tabela no Postgres
//@Data //Anotação do Lombok que gera Getters e Setters Automaticamente


public class Search {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//o banco gera o ID automatico
    private long id;
    @Column(nullable = false)//O termo buscado não pode ser vazio
    private String query;
    private LocalDateTime dataHora;
    private Integer totalResultados;
    private String usuario;

    @OneToMany(mappedBy = "pesquisa", cascade = CascadeType.ALL)
    private List<SearchResult> resultados;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getQuery() {
        return query;
    }

    public void setQuery(String query) {
        this.query = query;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public Integer getTotalResultados() {
        return totalResultados;
    }

    public void setTotalResultados(Integer totalResultados) {
        this.totalResultados = totalResultados;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public List<SearchResult> getResultados() {
        return resultados;
    }

    public void setResultados(List<SearchResult> resultados) {
        this.resultados = resultados;
    }
}
