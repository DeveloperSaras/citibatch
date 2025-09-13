package com.sks;

public class MyThread extends Thread {
	
	@Override
	public void run() {
		System.out.println("This is run by a thread called " + Thread.currentThread().getName());
	}
	
	public static void main(String[] args) {
		
		System.out.println("Program started by " + Thread.currentThread().getName());
		
		Thread t = new MyThread();
		
		t.start();
		
		System.out.println("Program ended by " + Thread.currentThread().getName());
	}

}
