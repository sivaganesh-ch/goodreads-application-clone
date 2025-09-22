package com.example.goodreads.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.goodreads.model.Publisher;

public interface PublisherJpaRepository extends JpaRepository<Publisher, Integer>{

}
