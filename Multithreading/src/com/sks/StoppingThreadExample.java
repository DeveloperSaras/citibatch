package com.sks;

public class StoppingThreadExample {
	
	public static void main(String[] args) {
		
		MyCustomThread t = new MyCustomThread();
		
		t.start();
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		t.stopMyThread();
		
		
		
	}

}
