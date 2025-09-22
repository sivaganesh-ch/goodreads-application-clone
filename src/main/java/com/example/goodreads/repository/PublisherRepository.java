package com.example.goodreads.repository;

import java.util.ArrayList;
import java.util.List;

import com.example.goodreads.model.Book;
import com.example.goodreads.model.Publisher;

public interface PublisherRepository {
	ArrayList<Publisher> getPublishers();
	Publisher getPublisherById(int publisherId);
	Publisher addPublisher(Publisher publisher);
	Publisher updatePublisher(int publisherId,Publisher publisher);
	void deletePublisher(int publisherId);
	List<Book> getPublisherBooks(int publisherId);
}
