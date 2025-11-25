package mk.ukim.finki.wp.lab.service.impl;

import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.repository.DishRepository;
import mk.ukim.finki.wp.lab.service.DishService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DishServiceImpl implements DishService {
    private final DishRepository dishRepository;

    public DishServiceImpl(DishRepository dishRepository) {
        this.dishRepository = dishRepository;
    }

    @Override
    public List<Dish> listDishes() {
        return dishRepository.findAll();
    }

    @Override
    public Dish findByDishId(String dishId) {
        return dishRepository.findByDishId(dishId);
    }

    @Override
    public Dish findById(Long id) {
        return dishRepository.findById(id).orElse(null);
    }

    @Override
    public Dish create(String dishId, String name, String cuisine, int preparationTime) {
        Dish d = new Dish(null, dishId, name, cuisine, preparationTime);
        return dishRepository.save(d);
    }

    @Override
    public Dish update(Long id, String dishId, String name, String cuisine, int preparationTime) {
        Optional<Dish> existing = dishRepository.findById(id);
        if (existing.isPresent()) {
            Dish d = existing.get();
            d.setDishId(dishId);
            d.setName(name);
            d.setCuisine(cuisine);
            d.setPreparationTime(preparationTime);
            return dishRepository.save(d);
        } else {
            return null; // caller should handle null (or throw)
        }
    }

    @Override
    public void delete(Long id) {
        dishRepository.deleteById(id);
    }
}