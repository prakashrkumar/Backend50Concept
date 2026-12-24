package com.backendConcept.BackendConcept;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.backendConcept.BackendConcept.entities.Author;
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
//		List<Author> authors = authorRepository.findAll();

		// reduce query
//		method-1
		List<Author> authors = authorRepository.findAuthorsWithBooks();
		System.out.println("authors size is:" + authors.size());
		authors.forEach(author -> {
			System.out.println(author.getName() + "has number of books " + author.getBooks().size() + "");
		});
	}
}
