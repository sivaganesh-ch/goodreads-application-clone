package com.example.goodreads.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.goodreads.model.Author;
import com.example.goodreads.model.Book;
import com.example.goodreads.service.AuthorJpaService;

@RestController
public class AuthorController {
	
	@Autowired
	private AuthorJpaService authorService;
	
	@GetMapping("/authors")
    public ArrayList<Author> getAuthors(){
        return authorService.getAuthors();
    }

    @GetMapping("/authors/{authorId}")
    public Author getBookById(@PathVariable("authorId") int authorId) {
        return authorService.getAuthorById(authorId);
    }

    @PostMapping("/authors")
    public Author addBook(@RequestBody Author author) {
        return authorService.addAuthor(author);
    } 

    @PutMapping("/authors/{authorId}")
    public Author updateAuthor(@PathVariable("authorId") int authorId, @RequestBody Author author) {
        return authorService.updateAuthor(authorId, author);
    }  

    @DeleteMapping("/authors/{authorId}")
    public void deleteAuthor(@PathVariable("authorId") int authorId){
    	authorService.deleteAuthor(authorId);
    }
	
	@GetMapping("/authors/{authorId}/books")
	public List<Book> getAuthorBooks(@PathVariable("authorId") int authorId){
		return authorService.getAuthorBooks(authorId);
	}
}
