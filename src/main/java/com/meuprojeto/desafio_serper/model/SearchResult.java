package com.meuprojeto.desafio_serper.model;
import jakarta.persistence.*;//importa as anotações do banco de dados
import lombok.Data;//importa o gerador de Getters/Setters

@Entity
@Table(name = "tb_resultado")
//@Data
public class SearchResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String titulo;

    @Column(columnDefinition = "TEXT")//O snippet pode ser longo, 'Text' evita erro de tamanho no postgres
    private String snippet;
    private String link;
    private Integer posicao;

    //esta é a ancora do relacionamento ManyToOne
    @ManyToOne
    @JoinColumn(name = "pesquisa_id")
    private Search pesquisa;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getSnippet() {
        return snippet;
    }

    public void setSnippet(String snippet) {
        this.snippet = snippet;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public Integer getPosicao() {
        return posicao;
    }

    public void setPosicao(Integer posicao) {
        this.posicao = posicao;
    }

    public Search getPesquisa() {
        return pesquisa;
    }

    public void setPesquisa(Search pesquisa) {
        this.pesquisa = pesquisa;
    }
}
