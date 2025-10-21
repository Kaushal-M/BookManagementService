package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.model.Book;
import com.example.demo.service.BookService;
import com.example.demo.service.S3Service;

@RestController
public class BookController {

	@Autowired
	BookService bookService;
	
	@Autowired
	S3Service s3Service;
	
	
	@PostMapping("/book/addbook")
	public ResponseEntity<Book> addbook( @RequestParam("isbn") long isbn,
            @RequestParam("title") String title,
            @RequestParam("author") String author,
            @RequestParam("quantity") long quantity,
            @RequestParam(value = "image", required = false) MultipartFile imageFile
    )
	{	
		try {
			String imageUrl=null;
			 if (imageFile != null && !imageFile.isEmpty()) {
	                String fileName = isbn + "_" + imageFile.getOriginalFilename();
	                imageUrl = s3Service.uploadFile(imageFile, fileName);
	            }
			 Book book = new Book(isbn, title, author, imageUrl, quantity);
			 return new ResponseEntity<Book>(bookService.addBook(book), HttpStatus.CREATED);
		}catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
	}
	
	@PutMapping("/book/updatebook")
	public ResponseEntity<Book> updateBook(@RequestParam("isbn") long isbn,@RequestBody Book book) throws Exception
	{
		try
		{
			return new ResponseEntity<Book>(bookService.updateBook(isbn, book),HttpStatus.OK);
		}catch(Exception e)
		{
			return new ResponseEntity<Book>(HttpStatus.NOT_FOUND);
		}
	}
	
	@GetMapping("/book/allbooks")
	public ResponseEntity<List<Book>> getAllBooks()
	{
		return new ResponseEntity<List<Book>>(bookService.getBooks(), HttpStatus.OK);
	}
	
	@GetMapping("/book/getbook")
	public ResponseEntity<Book> getBook(@RequestParam("isbn") long isbn)
	{
		Book temp=bookService.getBook(isbn);
		if(temp!=null) return new ResponseEntity<Book>(temp, HttpStatus.OK);
		
		return new ResponseEntity<Book>(HttpStatus.NOT_FOUND);
	}
	
	
	
}
