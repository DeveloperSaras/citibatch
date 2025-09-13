package com.sks;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MultiplicationController {

	@GetMapping("/info")
	public String info() {
		return "This is a simple get mapping from Multiplicaiton controller";
	}
	
	@PostMapping("/multiply")
	public String multiply(@RequestBody Number num) {
		int result = num.getN1() * num.getN2();
		return "the result = " + result;
	}
	
	
}
