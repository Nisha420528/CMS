package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Book;

public interface BookServc {
	
	public Boolean saveBook(Book book);
	public void updateBook(Book book);
	public List<Book> getAllBooks();
	public void deleteBookById(Integer id);
	public Book getBookById(Integer id);
}
