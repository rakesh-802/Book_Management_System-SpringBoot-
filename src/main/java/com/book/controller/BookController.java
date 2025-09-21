package com.book.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.book.entity.Book;
import com.book.entity.MyBookList;
import com.book.services.BookService;
import com.book.services.MyBookServices;

@Controller
public class BookController {

	@Autowired
	private BookService service;
	
	@Autowired
	private MyBookServices myServices;
	
	@GetMapping("/")
	public String home() {
		return "home";
	}

	@GetMapping("/book_register")
	public String bookRegister() {
		return "book_register";
	}
	
	@GetMapping("/available_books")
	public ModelAndView getAllBook() {
		List<Book> allBook = service.getAllBook();
//		ModelAndView mv=new ModelAndView();
//		mv.setViewName("available_books");
//		mv.addObject("books", allBook);
//		return mv;
		return new ModelAndView("available_books","books",allBook); //Instead of writing three statements 
	}
	
	@PostMapping("/save")
	public String addBook(@ModelAttribute Book book) {
		service.save(book);
		return "redirect:/available_books";
	}
	
	@GetMapping("/my_books")
	public String getMyBooks (Model model) {
		List<MyBookList> mb = myServices.getAllMyBooks();
		model.addAttribute("books", mb);	
		return "mybooks";
	}
	
	@GetMapping("/mylist/{id}")
	public String getMyList (@PathVariable("id") int id ) {
		Book b = service.getBookById(id);
		MyBookList mb= new MyBookList(b.getId(),b.getName(),b.getAuthor(),b.getPrice());
		myServices.saveMyBook(mb);
		return "redirect:/my_books";
	}
	
	@GetMapping("/editbook/{id}")
	public String editBook(@PathVariable("id") int id, Model model) {
		Book b = service.getBookById(id);
		model.addAttribute("book", b);
		return "bookedit";
	}
	
	@GetMapping("/deletebook/{id}")
	public String deleteBook(@PathVariable("id") int id) {
		service.deleteById(id);
		return "redirect:/available_books";
	}
	
}
