package com.sks;

public class Calculation {

	private static int number = 4;

	public static void multiply() {
		
		synchronized(Calculation.class) {
		
			for (int i = 1; i <= number; i++) {
				System.out.println(Thread.currentThread().getName() + " : square = " + i * i);
			}
		}
	}
}
