package com.meuprojeto.desafio_serper.dto;

import lombok.Data;
import java.util.List;

//@Data
public class SerperResponseDTO {
//    private String searchParameters;
    private List<SerperResultDTO> organic;

//    public String getSearchParameters() {
//        return searchParameters;
//    }

//    public void setSearchParameters(String searchParameters) {
//        this.searchParameters = searchParameters;
//    }

    public List<SerperResultDTO> getOrganic() {
        return organic;
    }

    public void setOrganic(List<SerperResultDTO> organic) {
        this.organic = organic;
    }
}
