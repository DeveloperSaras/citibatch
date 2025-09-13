package com.sks.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sks.entity.Book;
import com.sks.service.BookService;

@RestController
public class BookController {
	
	@Autowired
	BookService service;
	
	@RequestMapping("/books")
	public List<Book> getAllBooks(){
		return service.getAllBooks();
	}

}
