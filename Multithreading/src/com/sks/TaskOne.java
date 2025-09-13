package com.sks;

public class TaskOne implements Runnable {
	
	@Override
	public void run() {
		for(int i=11; i<=15; i++) {
			System.out.println(Thread.currentThread().getName() + " : " + i);
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

}
