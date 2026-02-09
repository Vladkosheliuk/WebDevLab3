package com.example.service;

import com.example.dto.BeverageDTO;
import com.example.model.Beverage;
import com.example.model.Category;
import com.example.repository.BeverageRepository;
import com.example.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BeverageService {

    private final BeverageRepository beverageRepository;
    private final CategoryRepository categoryRepository;

    public BeverageService(BeverageRepository beverageRepository,
                           CategoryRepository categoryRepository) {
        this.beverageRepository = beverageRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Beverage> getAll() {
        return beverageRepository.findAll();
    }

    public Beverage getById(Long id) {
        return beverageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Beverage not found with id: " + id));
    }

    public Beverage create(BeverageDTO dto) {

        if (beverageRepository.existsByNameIgnoreCaseAndTypeIgnoreCase(dto.getName(), dto.getType())) {
            throw new RuntimeException("Beverage with this name and type already exists");
        }

        Beverage beverage = new Beverage();
        beverage.setName(dto.getName());
        beverage.setType(dto.getType());
        beverage.setSize(dto.getSize());
        beverage.setPrice(dto.getPrice());
        beverage.setAvailable(dto.getAvailable());

        if (dto.getCategoryId() != null) {
            Category category = categoryRepository.findById(dto.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found with id: " + dto.getCategoryId()));
            beverage.setCategory(category);
        }

        return beverageRepository.save(beverage);
    }

    public Beverage update(Long id, BeverageDTO dto) {
        Beverage beverage = getById(id);

        if (!beverage.getName().equalsIgnoreCase(dto.getName()) ||
                !beverage.getType().equalsIgnoreCase(dto.getType())) {
            if (beverageRepository.existsByNameIgnoreCaseAndTypeIgnoreCase(dto.getName(), dto.getType())) {
                throw new RuntimeException("Beverage with this name and type already exists");
            }
        }

        beverage.setName(dto.getName());
        beverage.setType(dto.getType());
        beverage.setSize(dto.getSize());
        beverage.setPrice(dto.getPrice());
        beverage.setAvailable(dto.getAvailable());

        if (dto.getCategoryId() != null) {
            Category category = categoryRepository.findById(dto.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found with id: " + dto.getCategoryId()));
            beverage.setCategory(category);
        } else {
            beverage.setCategory(null);
        }

        return beverageRepository.save(beverage);
    }

    public void delete(Long id) {
        if (!beverageRepository.existsById(id)) {
            throw new RuntimeException("Beverage not found with id: " + id);
        }
        beverageRepository.deleteById(id);
    }
}
