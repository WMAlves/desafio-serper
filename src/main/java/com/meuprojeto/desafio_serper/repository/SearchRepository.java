package com.meuprojeto.desafio_serper.repository;
import com.meuprojeto.desafio_serper.model.Search;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface SearchRepository extends  JpaRepository<Search,Long > {

}
