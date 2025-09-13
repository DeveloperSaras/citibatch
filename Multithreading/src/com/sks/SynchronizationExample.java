package com.sks;

public class SynchronizationExample {
	
	public static void main(String[] args) {
		
		Runnable task = new Task();
		
		Thread t1 = new Thread(task);
		
		Thread t2 = new Thread(task);
		
		t1.start();
		t2.start();
		
		/*
		 * System.out.println("main thread line1");
		 * System.out.println("main thread line2");
		 * System.out.println("main thread line3");
		 */
		
	}
}
