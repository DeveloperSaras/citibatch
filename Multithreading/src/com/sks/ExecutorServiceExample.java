package com.sks;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorServiceExample {
	
	public static void main(String[] args) {
		
		ExecutorService service = Executors.newFixedThreadPool(5);
		
		for(int i=1; i<=10; i++) {
			Runnable task = new Task();
			service.execute(task);
		}
		
		service.shutdown();
		
		System.out.println("All tasks complete.");
	}
}
