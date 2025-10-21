package com.example.demo.service;

import java.util.List;
import java.util.Optional;
import org.springframework.http.MediaType;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.bookdto.Book;
import com.example.demo.model.Borrowing;
import com.example.demo.repository.BorrowingRepository;

@Service
public class BorrowingService {
	
	@Autowired
	RestTemplate restTemplate;
	
	@Autowired
	BorrowingRepository borrowingRepository;
	
	private final String bookUrl="http://localhost:8080/book";
	
	public Borrowing borrowBook(Borrowing borrowing) throws Exception
	{
		String getbookUrl=bookUrl+"/getbook?isbn="+borrowing.getIsbn();
		ResponseEntity<Book> response=restTemplate.getForEntity(getbookUrl, Book.class);
		if(response.getStatusCode()!=HttpStatus.OK)
		{
			throw new Exception("book with isbn number not found");
		}
		
		Book temp=response.getBody();
		
		if(temp.getQuantity()<=0)
		{
			throw new Exception("Book not available");
		}
		
		temp.setQuantity(temp.getQuantity()-1);
		
		String updatebookUrl=bookUrl+"/updatebook?isbn="+borrowing.getIsbn();
		
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);

		HttpEntity<Book> request = new HttpEntity<>(temp, headers);

		ResponseEntity<Book> updateResponse = restTemplate.exchange(
		    updatebookUrl,
		    HttpMethod.PUT,
		    request,
		    Book.class
		);


		if(updateResponse.getStatusCode()==HttpStatus.OK)
		{
			 return borrowingRepository.save(borrowing);
		}
		else
		{
			throw new Exception("unable to put data");
		}
	}
	
	public List<Borrowing> getAllDetails()
	{
		return borrowingRepository.findAll();
	}
	
	
	public Borrowing getBorrowing(Long id) {
	 Optional<Borrowing> borrowing = borrowingRepository.findById(id);
	 if (borrowing.isEmpty()) {
	 return null;
	 }
	 return borrowing.get();
	}
	
	
	
}
