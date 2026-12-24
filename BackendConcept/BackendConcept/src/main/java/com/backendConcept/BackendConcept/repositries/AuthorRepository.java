package com.backendConcept.BackendConcept.repositries;

import com.backendConcept.BackendConcept.config.AuthorWithBooksDto;
import org.springframework.data.jpa.repository.JpaRepository;

import com.backendConcept.BackendConcept.entities.Author;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AuthorRepository extends  JpaRepository<Author,Long>{
    // method to fetch author with books
    @Query("SELECT a FROM  Author a JOIN FETCH a.books")
    List<Author>findAuthorsWithBooks();
    @Query("SELECT new com.backendConcept.BackendConcept.config.AuthorWithBooksDto(a.id,a.name,b.name) FROM Author a JOIN a.books b")
    List<AuthorWithBooksDto>findAuthorsWithBooksDto();
}
