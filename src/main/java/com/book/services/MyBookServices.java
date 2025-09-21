package com.book.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.book.entity.MyBookList;
import com.book.repository.MyBookRepository;

@Service
public class MyBookServices {


	@Autowired
	private MyBookRepository myBookRepository;

	public void saveMyBook(MyBookList myBook) {
		
		myBookRepository.save(myBook);
	}

	public List<MyBookList> getAllMyBooks(){
		return myBookRepository.findAll();
	}
	
	public void deleteById(int id) {
		myBookRepository.deleteById(id);
	}
}
