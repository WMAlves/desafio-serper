package com.meuprojeto.desafio_serper.service;

import com.meuprojeto.desafio_serper.dto.SerperResponseDTO;
import com.meuprojeto.desafio_serper.dto.SerperResultDTO;
import com.meuprojeto.desafio_serper.model.Search;
import com.meuprojeto.desafio_serper.model.SearchResult;
import com.meuprojeto.desafio_serper.repository.SearchRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service

public class SearchService {
    private final Logger logger = LoggerFactory.getLogger(SearchService.class);
    @Value("${serper.api.key}") //aqui passo o valor armazenado em "serper.api.key" que está application.properties
    private String apiKey;//passando para a variavel key o valor recebido.


    @Value("${serper.api.url}")
    private String apiUrl;

    private final SearchRepository searchRepository;  //chamando a classe e cria objeto
    private final RestTemplate restTemplate; // Ferramenta de internet

    public SearchService(SearchRepository searchRepository, RestTemplate restTemplate) {
        this.searchRepository = searchRepository;
        this.restTemplate = restTemplate;
    }

    public void realizarPesquisa(String termo, String usuario) {
        //1. Configurar o "Envelope" (headers) da requisição para o Google
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("X-API-KEY", apiKey);

        //2. Cria o corpo da requisição (O que o serper espera receber)
        String jsonRequest = "{\"q\":\"" + termo + "\",\"gl\":\"br\",\"hl\":\"pt-br\"}";
        HttpEntity<String> entity = new HttpEntity<>(jsonRequest, headers);


        // Adicione isso para ver o JSON bruto no console do IntelliJ
        String rawResponse = restTemplate.postForObject(apiUrl, entity, String.class);
        System.out.println("RETORNO DO GOOGLE: " + rawResponse);


        //3. Dispara a busca e recebe a resposta no nosso DTO
        ResponseEntity<SerperResponseDTO> response = restTemplate.postForEntity(apiUrl, entity, SerperResponseDTO.class);
        if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
            // 4. Transformar o DTO (caixa de transporte) em Entity (Estrutura de banco)
            Search pesquisa = new Search();
            pesquisa.setQuery(termo);
            pesquisa.setUsuario(usuario);
            pesquisa.setDataHora(LocalDateTime.now());

            List<SearchResult> resultados = new ArrayList<>();

            // Loop(repetição) para converter cada resultado do Google no nosso formato de tabela
            response.getBody().getOrganic().forEach(res -> {
                SearchResult item = new SearchResult();
                item.setTitulo(res.getTitle());
                item.setLink(res.getLink());
                item.setSnippet(res.getSnippet());
                item.setPosicao(res.getPosition());
                item.setPesquisa(pesquisa); // Vincula o filho ao pai (Relacionamento)
                resultados.add(item);
            });

            pesquisa.setResultados(resultados);
            pesquisa.setTotalResultados(resultados.size());
            logger.info(pesquisa.toString());



            // 5. O momento final: Salvar tudo no Postgres de uma vez só!
            searchRepository.save(pesquisa);
        }
    }
}



