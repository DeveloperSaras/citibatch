package com.sks;

public class StaticSynchronizationExample implements Runnable {
	
	@Override
	public void run() {
		Calculation.multiply();
	}
	
	
	public static void main(String[] args) {
		
		Runnable rt = new StaticSynchronizationExample();
		
		Thread t1 = new Thread(rt);
		Thread t2 = new Thread(rt);
		
		t1.start();
		t2.start();
		
	}

}
