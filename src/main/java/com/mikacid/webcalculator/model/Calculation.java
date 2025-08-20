package com.mikacid.webcalculator.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Calculation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private double a; 
	private double b;
	private String operation;
	private double result;
	
	// Builders
	
	public Calculation() {
		// empty builder
	}
	
	public Calculation(Long id, double a, double b, String operation, double result) {
		this.id = id;
		this.a = a;
		this.b = b;
		this.operation = operation;
		this.result = result;
	}


	// Getters & Setters
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public double getA() {
		return a;
	}
	public void setA(double a) {
		this.a = a;
	}
	public double getB() {
		return b;
	}
	public void setB(double b) {
		this.b = b;
	}
	public String getOperation() {
		return operation;
	}
	public void setOperation(String operation) {
		this.operation = operation;
	}
	public double getResult() {
		return result;
	}
	public void setResult(double result) {
		this.result = result;
	}

	
	// toString
	@Override
	public String toString() {
		return "Calculation [id=" + id + ", a=" + a + ", b=" + b + ", operation=" + operation + ", result=" + result
				+ "]";
	}
	
	
	
}
