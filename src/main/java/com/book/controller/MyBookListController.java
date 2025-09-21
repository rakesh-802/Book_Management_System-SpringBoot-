package com.book.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.book.services.MyBookServices;

@Controller
public class MyBookListController {

	@Autowired
	private MyBookServices myBookServices;
	
	@GetMapping("/deletemylist/{id}")
	public String deleteMyList(@PathVariable("id") int id) {
		myBookServices.deleteById(id);
		return "redirect:/my_books";
	}
}
