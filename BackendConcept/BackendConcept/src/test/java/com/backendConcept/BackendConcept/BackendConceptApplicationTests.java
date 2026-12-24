package com.backendConcept.BackendConcept;

import java.util.List;

import com.backendConcept.BackendConcept.config.AuthorWithBooksDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.backendConcept.BackendConcept.repositries.AuthorRepository;

import jakarta.transaction.Transactional;

@SpringBootTest
class BackendConceptApplicationTests {

	@Autowired
	private AuthorRepository authorRepository;

	@Test
	void contextLoads() {
	}

	@Test
	@Transactional
	public void testQueryProblem() {

		List<AuthorWithBooksDto> authorWithBooksDtos = authorRepository.findAuthorsWithBooksDto();
		System.out.println("Number of books"+ authorWithBooksDtos.size());
		authorWithBooksDtos.forEach(item -> {
			System.out.println("AuthorID -"+ item.getId()+":" +item.getAuthorName()+ ":"+ item.getBookName());
		});
	}
}
