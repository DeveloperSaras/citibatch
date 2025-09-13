package com.sks;

public class SleepExample {

	public static void main(String[] args) {
		
		Runnable task = new Task();
		
		Thread t = new Thread(task);
		t.start();
		
		
		
		
	}
	
}
