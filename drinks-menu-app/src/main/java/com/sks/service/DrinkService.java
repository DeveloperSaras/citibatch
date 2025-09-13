package com.sks.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sks.entity.Drink;
import com.sks.repo.DrinkRepository;

@Service
public class DrinkService {
	
	@Autowired
	private DrinkRepository repo;
	
	public Iterable<Drink> findAll(){
		return repo.findAll();
	}
	
	public Iterable<Drink> findByName(String name){
		return repo.findByNameContaining(name);
	} 
	
	public Drink saveDrink(Drink drink) {
		repo.save(drink);
		return drink;
	}

}
