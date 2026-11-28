package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Book;
import com.example.demo.repo.BookRepo;

@Service
public class BookServiceImpl implements BookServc{
	@Autowired
	private BookRepo bookRepo;

	@Override
	public Boolean saveBook(Book book) {
		book.setActiveSW("Y");
		 Book save = bookRepo.save(book);
		 if(save!= null) {
			 return true;
		 }
		 return false;
	}

	@Override
	public void updateBook(Book book) {
		bookRepo.save(book);
	}

	@Override
	public List<Book> getAllBooks() {
		// it will show all data on UI even we do soft delete.
	//	return bookRepo.findAll();
		System.out.println("hello" +
				"hii");
		return bookRepo.findByActiveSW("Y");
	}

	@Override
	public void deleteBookById(Integer id) {
		//this is hard delete...
		//bookRepo.deleteById(id);
		
		//To do soft delete...
		Optional<Book> byId = bookRepo.findById(id);
		if(byId.isPresent()) {
			Book book = byId.get();
			book.setActiveSW("N");
			bookRepo.save(book);
		}
		
	}

	@Override
	public Book getBookById(Integer id) {
		Optional<Book> byId = bookRepo.findById(id);
		if(byId.isPresent()) {
			Book book = byId.get();
			return book;
		}
		return null;
	}
	

}
