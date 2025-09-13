package com.sks;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class BookStreamExample {
	
	public static void main(String[] args) {
		
		List<Book> books = new ArrayList<>();
		books.add(new Book("Learn Java in 21 Days", 500.90));
		books.add(new Book("Midnight Children", 546.90));
		books.add(new Book("The Monk who sold his ferrari", 300.99));
		books.add(new Book("Let it snow", 455));
		
		//find the books whose price is more than 400
		Stream<Book> stream = books.stream();
		
		List<Book> filteredList = stream.filter(b -> b.getPrice() >= 500).collect(Collectors.toList());
		
		filteredList.forEach(System.out :: println);
		
	}

}
