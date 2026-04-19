package com.meuprojeto.desafio_serper.controller;

import com.meuprojeto.desafio_serper.service.SearchService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController // Define que esta classe é uma API
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    // A URL que você vai acessar: http://localhost:8080/pesquisar?termo=engenharia
    @GetMapping("/pesquisar")
    public String pesquisar(@RequestParam String termo) {
        try {
            // Chamamos o serviço que você acabou de criar!
            searchService.realizarPesquisa(termo, "Teste William");
            return "Busca realizada com sucesso para: " + termo + ". Verifique seu banco de dados!";
        } catch (Exception e) {
            return "Erro ao realizar busca: " + e.getMessage();
        }
    }
}