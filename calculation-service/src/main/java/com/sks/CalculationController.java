package com.sks;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class CalculationController {

	@Autowired
	private RestTemplate restTemplate;
	
	@GetMapping("/info")
	public String info() {
		
		String url = "http://localhost:8080/info";
		
		String response = restTemplate.getForObject(url, String.class);
		
		return "This is from calc service : " + response;
	}
	
	@PostMapping("/calc/{n1}/{n2}")
	public ResponseEntity<String> multiply(@PathVariable int n1, @PathVariable int n2){
		
		String url="http://localhost:8080/multiply";
		Number num = new Number(n1, n2);
		
		ResponseEntity<String> result = restTemplate.postForEntity
				(url, num, String.class);
		
		return result;
	}
	
	
}
