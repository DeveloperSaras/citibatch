package com.sks;

public class DefaultMethodClass implements DefaultMethodInterface {

	@Override
	public void display() {
		System.out.println("From inside display method");
	}
	
	@Override
	public void print() {
		System.out.println("From inside overridden method print");
	}
	
	public static void main(String[] args) {
		
		DefaultMethodInterface obj = new DefaultMethodClass();
		
		obj.display();
		obj.print();
		
		DefaultMethodInterface.info();
		
		
	}
	
}