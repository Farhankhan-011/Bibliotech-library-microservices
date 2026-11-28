package com.bibliotech.book.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bibliotech.book.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

}