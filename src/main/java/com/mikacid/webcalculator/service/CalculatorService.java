package com.mikacid.webcalculator.service;

import org.springframework.stereotype.Service;

import com.mikacid.webcalculator.model.Calculation;
import com.mikacid.webcalculator.repository.CalculationRepository;

@Service
public class CalculatorService {
	
	private final CalculationRepository repository;
	
	public CalculatorService(CalculationRepository repository) {
		this.repository = repository;
	}
	
	public Calculation add(double a, double b) {
		double result = a + b;
		Calculation calculation = new Calculation();
		calculation.setA(a);
		calculation.setB(b);
		calculation.setOperation("add");
		calculation.setResult(result);
		return repository.save(calculation);		// saves in DB and returns object
	}
	
	public Calculation subtract(double a, double b) {
		double result = a - b;
		Calculation calculation = new Calculation();
		calculation.setA(a);
		calculation.setB(b);
		calculation.setOperation("subtract");
		calculation.setResult(result);
		return repository.save(calculation);
	}
	
	public Calculation multiply(double a, double b) {
		double result = a * b;
		Calculation calculation = new Calculation();
		calculation.setA(a);
		calculation.setB(b);
		calculation.setOperation("multiply");
		calculation.setResult(result);
		return repository.save(calculation);
	}
	
	public Calculation divide(double a, double b) {
		if (b == 0) {
			throw new IllegalArgumentException("Cannot divide by zero.");
		}
		double result = a / b;
		Calculation calculation = new Calculation();
		calculation.setA(a);
		calculation.setB(b);
		calculation.setOperation("divide");
		calculation.setResult(result);
		return repository.save(calculation);
	}
}
