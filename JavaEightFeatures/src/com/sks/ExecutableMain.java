package com.sks;

public class ExecutableMain {
	
	public static void main(String[] args) {
		
		/*
		Executable obj1 = new ExecutableImpl1();
		Executable obj2 = new ExecutableImpl2();
		
		obj1.execute();
		obj2.execute();
		*/
		
		Executable obj1 = (s) -> {System.out.println("Hello, " + s + ", Executing in way one");};
		Executable obj2 = (s) -> {System.out.println("Hello, " + s + ", Executing in way two");};
		
		
		obj1.execute("Ram");
		obj2.execute("Shyam");
		
		
	}

}
