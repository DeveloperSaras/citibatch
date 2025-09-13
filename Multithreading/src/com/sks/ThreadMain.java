package com.sks;

public class ThreadMain {
	
	public static void main(String[] args) {
		
		Runnable rt = new Task();
		Runnable rtOne = new TaskOne();
		
		Thread t1 = new Thread(rt);
		t1.setName("Arjun-Thread");
		t1.start();
		Thread t2 = new Thread(rtOne);
		t2.setName("Shankar-Thread");
		
		try {
			t1.join();          //join t1 thread when it finishes
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		
		t2.start();
		
		try {
			t2.join();          //join t1 thread when it finishes
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println("Main program ended");
		
		
	}

}
