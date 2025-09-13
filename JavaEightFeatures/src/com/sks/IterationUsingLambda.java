package com.sks;

import java.util.HashMap;
import java.util.Map;

public class IterationUsingLambda {
	
public static void main(String[] args) {
		
		Map<Integer, String> names = new HashMap<>();
		names.put(1, "Arjun");
		names.put(2, "Shankar");
		names.put(3, "Javed");
		
		
		names.forEach((k, v) -> {
			System.out.println("Key : " + k);
			System.out.println("Value : " + v);
		});
		
		
		
}

}
