package com.example.repository;

import com.example.model.Beverage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeverageRepository extends JpaRepository<Beverage, Long> {

    boolean existsByNameIgnoreCaseAndTypeIgnoreCase(String name, String type);
}
