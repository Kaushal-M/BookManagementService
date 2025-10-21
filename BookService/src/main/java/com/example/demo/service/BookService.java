package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;

@Service
public class BookService {
	
	@Autowired
	BookRepository bookRepository;
	
	public Book addBook(Book book)
	{
		return bookRepository.save(book);
	}
	
	public Book updateBook(long isbn,Book book) throws Exception
	{
		Book temp=bookRepository.findById(isbn).orElse(null);
		if(temp==null)
		{
			throw new Exception("Book with isbn not found");
		}
		temp.setAuthor(book.getAuthor());
		temp.setImage(book.getImage());
		temp.setQuantity(book.getQuantity());
		temp.setTitle(book.getTitle());
		return bookRepository.save(temp);
	}
	
	public List<Book> getBooks()
	{
		return bookRepository.findAll();
	}
	
	public Book getBook(long isbn)
	{
		return bookRepository.findById(isbn).orElse(null);
	}
}
