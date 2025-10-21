package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Borrowing;
import com.example.demo.service.BorrowingService;

@RestController
public class BorrowingController {
	
	@Autowired
	BorrowingService borrowingService;
	
	@PostMapping("/borrowing/getbook")
	public ResponseEntity<Borrowing> borrowBook(@RequestBody Borrowing borrowing)
	{
		try {
			return new ResponseEntity<Borrowing>(borrowingService.borrowBook(borrowing),HttpStatus.OK);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			return new ResponseEntity<Borrowing>(HttpStatus.BAD_REQUEST);
		}
	}
	
	
	@GetMapping("/borrowing/getall")
	public ResponseEntity<List<Borrowing>> getAll()
	{
		return new ResponseEntity<List<Borrowing>>(borrowingService.getAllDetails(), HttpStatus.OK);
	}
	
	@GetMapping("/borrowing/getborrowing")
	public ResponseEntity<Borrowing> getborrowing(@RequestParam long id)
	{
		Borrowing temp=borrowingService.getBorrowing(id);
		if(temp!=null)return new ResponseEntity<Borrowing>(temp,HttpStatus.OK);
		return new ResponseEntity<Borrowing>(HttpStatus.NOT_FOUND);
	}
	

}
