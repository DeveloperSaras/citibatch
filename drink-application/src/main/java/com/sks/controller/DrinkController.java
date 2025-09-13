package com.sks.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.sks.model.Drink;
import com.sks.service.DrinkService;

//http://localhost:8080/drink-application/drink/all
@Controller
@RequestMapping("/drink")
public class DrinkController {
	
	@Autowired
	private DrinkService service;
	
	@RequestMapping("/all")
	public ModelAndView getDrinks() {
		List<Drink> drinks = service.getAllDrinks();
		ModelAndView mv = new ModelAndView("displayDrink");
		// /WEB-INF/views/displayDrink.jsp
		mv.addObject("drinks", drinks);
		
		return mv;
	}
	
	

}
