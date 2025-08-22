package com.mikacid.webcalculator.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mikacid.webcalculator.model.Calculation;

public interface CalculationRepository extends JpaRepository<Calculation, Long>{

}
