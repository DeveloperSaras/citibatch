package com.sks.repo;

import org.springframework.data.repository.CrudRepository;

import com.sks.entity.Book;

public interface BookRepository extends CrudRepository<Book, Integer>{

}
