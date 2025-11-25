package mk.ukim.finki.wp.lab.repository.impl;

import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.repository.DishRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryDishRepository implements DishRepository {
    private static final AtomicLong COUNTER = new AtomicLong(0);

    @Override
    public List<Dish> findAll() {
        return DataHolder.dishes;
    }

    @Override
    public Dish findByDishId(String dishId) {
        return DataHolder.dishes.stream().filter(dish -> dish.getDishId().equals(dishId)).findFirst().orElse(null);
    }

    @Override
    public Optional<Dish> findById(Long id) {
        return DataHolder.dishes.stream()
                .filter(d -> d.getId() != null && d.getId().equals(id))
                .findFirst();
    }

    @Override
    public Dish save(Dish dish) {
        if (dish.getId() == null) {
            // New dish -> assign id and add
            dish.setId(COUNTER.incrementAndGet());
            DataHolder.dishes.add(dish);
            return dish;
        } else {
            // Update existing
            Optional<Dish> existingOpt = findById(dish.getId());
            if (existingOpt.isPresent()) {
                Dish existing = existingOpt.get();
                existing.setDishId(dish.getDishId());
                existing.setName(dish.getName());
                existing.setCuisine(dish.getCuisine());
                existing.setPreparationTime(dish.getPreparationTime());
                return existing;
            } else {
                // If not found, treat as new (assign new id)
                dish.setId(COUNTER.incrementAndGet());
                DataHolder.dishes.add(dish);
                return dish;
            }
        }
    }

    @Override
    public void deleteById(Long id) {
        DataHolder.dishes.removeIf(d -> d.getId() != null && d.getId().equals(id));
    }
}