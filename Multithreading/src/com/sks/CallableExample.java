package com.sks;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableExample {
	
	public static void main(String[] args) {
		
		
		Callable task1 = new CallableTask("Welcome to java");
		Callable task2 = new CallableTask("Java is fun to learn");
		
		ExecutorService service = Executors.newFixedThreadPool(5);
		
		Future<String> future1 = service.submit(task1);
		Future<String> future2 = service.submit(task2);
		
		String output1 = null;
		String output2 = null;
		
		try {
			output1 = future1.get();
		} catch (InterruptedException | ExecutionException e) {
			e.printStackTrace();
		}
		
		try {
			output2 = future2.get();
		} catch (InterruptedException | ExecutionException e) {
			e.printStackTrace();
		}
		
		System.out.println("The output of the callble task1 is : " + output1);
		System.out.println("The output of the callble task2 is : " + output2);
		
		System.out.println("The main program ended successfully.");
		
		service.shutdown();
		
	}
}