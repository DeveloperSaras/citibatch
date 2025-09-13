package com.sks;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CricketerMain {
	
	public static void main(String[] args) {
		
		List<Cricketer> list = new ArrayList<>();
		
		list.add(new Cricketer("Virat Kohli", 10000, 20));
		list.add(new Cricketer("Ravinda Jadeja", 3000, 200));
		list.add(new Cricketer("Ravichandran Ashwin", 4000, 350));
		list.add(new Cricketer("Shubman Gill", 4000, 5));
		
		Collections.sort(list, (c1, c2) -> {
			return c1.getName().compareTo(c2.getName());
		});
		
		//list.forEach(c -> System.out.println(c));
		
		list.forEach(System.out::println);
		
		
		Collections.sort(list, (c1, c2) -> {
			return -1 * Integer.valueOf(c1.getNoOfRuns()).compareTo(c2.getNoOfRuns());
		});
		//System.out.println("________________________________________________");
		//list.forEach(c -> System.out.println(c));
		
		Collections.sort(list, (c1, c2) -> {
			return -1 * Integer.valueOf(c1.getNoOfWickets()).compareTo(c2.getNoOfWickets());
		});
		//System.out.println("________________________________________________");
		//list.forEach(c -> System.out.println(c));
		
		
		
	}

}
