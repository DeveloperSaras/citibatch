package com.sks;

public class MethodReferenceExample {
	
	
	public static void main(String[] args) {
		
		ABC abc = s -> ("Hello, " + s);
		String text = abc.info("Saras");
		System.out.println(text);
		
		ABC obj = new XYZ() :: print;
		
		text = obj.info("Hello");
		
		System.out.println(text);
		
		
	}

}
