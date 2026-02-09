package com.example.controller;

import com.example.dto.BeverageDTO;
import com.example.model.Beverage;
import com.example.service.BeverageService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/beverages")
public class BeverageController {

    private final BeverageService service;

    public BeverageController(BeverageService service) {
        this.service = service;
    }

    @GetMapping
    public List<Beverage> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Beverage getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Beverage create(@Valid @RequestBody BeverageDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public Beverage update(@PathVariable Long id,
                           @Valid @RequestBody BeverageDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}