package com.sks;

public class CalculationLambda {
	
	
	public static void main(String[] args) {
		
		Calculation c = (n1, n2) -> { 
			System.out.println("*");
			return n1 * n2;
			};
		
		int result = c.calculate(12, 5);
		
		System.out.println(result);
		
		Calculation c1 = MathOperations :: getRemainder;
		result = c1.calculate(123, 100);
		
		System.out.println("Remainder is : " + result);
		
		
		
	}

}
