package com.example.goodreads.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.goodreads.model.Author;

public interface AuthorJpaRepository extends JpaRepository<Author, Integer>{

}
