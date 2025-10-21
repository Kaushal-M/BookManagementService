package com.example.demo.bookdto;



public class Book {

	
	long isbn;
	

	String title;
	

	String author;
	
	
	String image;
	

	long quantity;

	public long getIsbn() {
		return isbn;
	}

	public void setIsbn(long isbn) {
		this.isbn = isbn;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	public long getQuantity() {
		return quantity;
	}

	public void setQuantity(long quantity) {
		this.quantity = quantity;
	}
	
	Book(){}

	public Book(long isbn, String title, String author, String image, long quantity) {
		super();
		this.isbn = isbn;
		this.title = title;
		this.author = author;
		this.image = image;
		this.quantity = quantity;
	}

	public Book(long isbn, String title, String author, long quantity) {
		super();
		this.isbn = isbn;
		this.title = title;
		this.author = author;
		this.quantity = quantity;
	}
	
	
}
