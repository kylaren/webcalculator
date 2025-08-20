package com.mikacid.webcalculator;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.mikacid.webcalculator.model.Calculation;
import com.mikacid.webcalculator.service.CalculatorService;

@SpringBootApplication
public class CalculatorAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(CalculatorAppApplication.class, args);
	}
	
	/*
	@Bean
    CommandLineRunner run(CalculatorService service) {
        return args -> {
            Calculation calc = service.divide(3, 0);
            System.out.println("3 / 0 = " + calc.getResult());
        };
    }
    */
	
}
