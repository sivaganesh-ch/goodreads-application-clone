package com.example.goodreads.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
public class Book {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;
	
	@Column(name = "name")
	private String name;

	@Column(name = "imageurl")
	private String imageUrl;

    @ManyToOne
    @JoinColumn(name = "publisherid")
    private Publisher publisher;

    // Declaring a list of authors instances
    @ManyToMany
    @JoinTable(
              name = "book_author",
              joinColumns = @JoinColumn(name = "bookid"),
              inverseJoinColumns = @JoinColumn(name = "authorid"))
    @JsonIgnoreProperties("books") 
    private List<Author> authors = new ArrayList<>();

    public Book(){}
    public Book(int id, String name, String imageUrl) {
    	this.id = id;
    	this.name = name;
    	this.imageUrl = imageUrl;
    }
    
    

    public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getImageUrl() {
		return imageUrl;
	}
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
	public Publisher getPublisher() {
		return publisher;
	}
	public void setPublisher(Publisher publisher) {
		this.publisher = publisher;
	}
	
	// Declare a getter method for the author instances
    public List<Author> getAuthors() {
        return authors;
    }

    // Declare a setter method for the author instances
    public void setAuthors(List<Author> authors) {
        this.authors = authors;
    }
    
    
}