package com.backendConcept.BackendConcept.config;

import com.backendConcept.BackendConcept.entities.Book;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuthorWithBooksDto {

    private Long id;
    private String authorName;
    private String bookName;
}
