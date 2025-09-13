package com.sks.service;

import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import com.sks.CalculationServiceApplication;
import com.sks.entity.Book;
import com.sks.repo.BookRepository;

@SpringBootTest(classes=CalculationServiceApplication.class)
public class BookServiceTest {
	
	@Mock
	private BookRepository mockRepo;
	
	@InjectMocks
	private BookService service = new BookService();
	
	@Test
	public void testGetAllBooks() {
		
		List<Book> mockedList = Arrays.asList(new Book(1, "The tomb of sand", 
				"Geetanjali Shri", 400, "available"), new Book(2, "Midnight Children", 
						"Salman Rushdi", 500, "available"));
		
		when(mockRepo.findAll()).thenReturn(mockedList);
		
		List<Book> actualResult = service.getAllBooks();
		
		Assertions.assertNotEquals(null, actualResult);
		
		
		Random rd = new Random();
		int randomIndex = rd.nextInt(2);
		System.out.println("randomIndex : " + randomIndex);
		Assertions.assertTrue(actualResult.get(randomIndex).getName().endsWith("-B"));
		//Assertions.assertEquals("The tomb of sand-B", actualResult.get(0).getName());
		
	}
	
	

}
