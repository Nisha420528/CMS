package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.example.demo.entity.Book;
import com.example.demo.service.BookServc;

@Controller
public class BookController {
	
	@Autowired
	private BookServc bookService;
	
	@GetMapping("/index")
	public ModelAndView index() {
		ModelAndView mav= new ModelAndView();
		mav.addObject("book",new Book());
		mav.setViewName("index");
		return mav;
	}
	
	@GetMapping("/edit")
	public ModelAndView edit(@RequestParam Integer bookId) {
		ModelAndView mav= new ModelAndView();
		Book bookById = bookService.getBookById(bookId);
		mav.addObject("book", bookById);
		mav.setViewName("index");
		return mav;
	}
	
	@PostMapping("/book")
	public ModelAndView saveBook(Book book) {
		ModelAndView mav= new ModelAndView();
		Boolean saveBook = bookService.saveBook(book);
		if(saveBook) {
		mav.addObject("successMsg", "Save successfully...");
		}else {
		mav.addObject("errMsg", "failed!!!!");
		}
		mav.setViewName("/index");
		return mav;
	}
	
	@GetMapping("/books")
	public ModelAndView getAllBooks() {
		ModelAndView mav= new ModelAndView();
		List<Book> allBooks = bookService.getAllBooks();
		mav.addObject("books",allBooks);
		mav.setViewName("showbooks");
		return mav;
	}
	@GetMapping("/delete")
	public ModelAndView deleteById(@RequestParam Integer bookId) {
		ModelAndView mav= new ModelAndView();
		bookService.deleteBookById(bookId);
		mav.addObject("deleteMsg", "Record is deleted...");
		 mav.addObject("books", bookService.getAllBooks());
		mav.setViewName("showbooks");
		return mav;
	}
}
