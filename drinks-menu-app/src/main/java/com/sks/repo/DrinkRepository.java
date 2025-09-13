package com.sks.repo;

import org.springframework.data.repository.CrudRepository;

import com.sks.entity.Drink;

public interface DrinkRepository extends CrudRepository<Drink, Integer>{
	
	//List<Drink> findAll();
	//Drink findById(int id);
	Iterable<Drink> findByNameContaining(String name);
	

}
