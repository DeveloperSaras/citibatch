package com.sks;

public interface DefaultMethodInterface {
	
	void display();
	
	default void print() {
		System.out.println("From inside default method print");
	}
	
	static void info() {
		System.out.println("From inside static method info");
	}

}