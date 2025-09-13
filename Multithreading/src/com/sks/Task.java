package com.sks;

public class Task implements Runnable {
	
	
	//instance synchronization
	@Override
	public void run() {
		
		System.out.println("Line one doesn't require synchronization");
		
		synchronized(this){
			for(int i=1; i<=5; i++) {
				System.out.println(Thread.currentThread().getName() + " : " + i);
				
			}	
		}
		
		
		System.out.println("Line two doesn't require synchronization");
	}

}
