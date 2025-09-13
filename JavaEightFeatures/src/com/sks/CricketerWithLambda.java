package com.sks;

import java.util.ArrayList;
import java.util.List;

public class CricketerWithLambda {
	
	public static void main(String[] args) {
		
		List<Cricketer> cList = new ArrayList<>();
		cList.add(new Cricketer("Kohli", 4000, 12));
		cList.add(new Cricketer("Rohit", 5000, 4));
		cList.add(new Cricketer("Gill", 3000, 0));
		
		cList.forEach(c -> System.out.println(c));
		
		
	}

}
