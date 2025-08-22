package com.mikacid.webcalculator.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mikacid.webcalculator.model.Calculation;
import com.mikacid.webcalculator.service.CalculatorService;

@RestController
@RequestMapping("/api/cal")
public class CalculationController {
	
	private final CalculatorService service;
	
	public CalculationController(CalculatorService service) {
		this.service = service;
	}
	
	@GetMapping("/add")
	public Calculation add(@RequestParam double a, @RequestParam double b) {
		return service.add(a, b);
	}
	
	@GetMapping("/subtract")
	public Calculation subtract(@RequestParam double a, @RequestParam double b) {
		return service.subtract(a, b);
	}
	
	@GetMapping("/multiply") 
	public Calculation multiply(@RequestParam double a, @RequestParam double b) {
		return service.multiply(a, b);
	}
	
	@GetMapping("/divide")
	public Calculation divide(@RequestParam double a, @RequestParam double b) {
		return service.divide(a, b);
	}

}
