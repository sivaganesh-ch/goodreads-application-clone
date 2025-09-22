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

import com.example.goodreads.model.Book;
import com.example.goodreads.model.Publisher;
import com.example.goodreads.service.PublisherJpaService;

@RestController
public class PublisherController {
	@Autowired
	private PublisherJpaService publisherService;
	
	@GetMapping("/publishers")
    public ArrayList<Publisher> getPublishers(){
        return publisherService.getPublishers();
    }

    @GetMapping("/publishers/{publisherId}")
    public Publisher getPublisherById(@PathVariable("publisherId") int publisherId) {
        return publisherService.getPublisherById(publisherId);
    }

    @PostMapping("/publishers")
    public Publisher addPublisher(@RequestBody Publisher publisher) {
        return publisherService.addPublisher(publisher);
    } 

    @PutMapping("/publishers/{publisherId}")
    public Publisher updatePublisher(@PathVariable("publisherId") int publisherId, @RequestBody Publisher publisher) {
        return publisherService.updatePublisher(publisherId, publisher);
    }  

    @DeleteMapping("/publishers/{publisherId}")
    public void deletePublisher(@PathVariable("publisherId") int publisherId){
    	publisherService.deletePublisher(publisherId);
    }
	
	@GetMapping("/publishers/{publisherId}/books")
	public List<Book> getPublisherBooks(@PathVariable("publisherId") int publisherId){
		return publisherService.getPublisherBooks(publisherId);
	}
}
