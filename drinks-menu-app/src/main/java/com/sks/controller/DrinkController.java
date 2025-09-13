package com.sks.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sks.entity.Drink;
import com.sks.service.DrinkService;

@RestController
@RequestMapping("/drink")
public class DrinkController {
	
	@Autowired
	private DrinkService service;
	
	//http://localhost:8080/drink/all
	@GetMapping("/all")
	public Iterable<Drink> showAllDrinks(){
		return service.findAll();
	}
	
	@GetMapping("/{name}")
	public Iterable<Drink> showDrinksByName(@PathVariable String name){
		return service.findByName(name);
	}
	
	@PostMapping("/save")
	public ResponseEntity<Drink> saveDrink(@RequestBody Drink drink) {
		
		service.saveDrink(drink);
		
		ResponseEntity<Drink> re = new ResponseEntity<>(drink, HttpStatus.OK);
		return re;
	}

}
