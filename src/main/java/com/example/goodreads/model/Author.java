package com.example.goodreads.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;

@Entity
@Table(name = "author")
public class Author {
	@Id
	@Column(name="authorid")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    private int authorId;
	
	@Column(name="authorname")
    private String authorName;
	
    // Declaring a list of book instances
    @ManyToMany(mappedBy = "authors")
    @JsonIgnoreProperties("authors")
    private List<Book> books = new ArrayList<>();


    public Author(){}
    
    

    public int getAuthorId() {
		return authorId;
	}

	public void setAuthorId(int authorId) {
		this.authorId = authorId;
	}

	public String getAuthorName() {
		return authorName;
	}

	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}

	// Declare a getter method for the book instances
    public List<Book> getBooks() {
        return books;
    }

    // Declare a setter method for the book instances
    public void setBooks(List<Book> books) {
        this.books = books;
    }
}