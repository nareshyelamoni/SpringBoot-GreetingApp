package com.naresh.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.naresh.service.IGreetingService;


@Controller
public class GreetingController {
	@Autowired
	private IGreetingService greeting;
	
	@GetMapping("/wishes")
	public String greetingWish(Model model ) {
		String wish=greeting.greatingWishes("Praneetha");
		model.addAttribute("greet", wish);
		return "home";
	}

}
