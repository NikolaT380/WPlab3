package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class DataHolder {
    public static List<Chef> chefs = new ArrayList<>();
    public static List<Dish> dishes = new ArrayList<>();
    private static final AtomicLong DISH_COUNTER = new AtomicLong(0);

    @PostConstruct
    public void init() {
        chefs.add(new Chef(0L, "Gordon", "Ramsay", "World-renowned chef with 16 Michelin stars", new ArrayList<>()));
        chefs.add(new Chef(1L, "Massimo", "Bottura", "Italian chef and restaurateur", new ArrayList<>()));
        chefs.add(new Chef(2L, "Dominique", "Crenn", "French chef focused on modern cuisine", new ArrayList<>()));
        chefs.add(new Chef(3L, "Ana", "Ros", "Slovenian chef known for seasonal cooking", new ArrayList<>()));
        chefs.add(new Chef(4L, "Jose", "Andres", "Spanish-American chef and humanitarian", new ArrayList<>()));

        dishes.add(new Dish(DISH_COUNTER.incrementAndGet(), "dish_0", "Pasta Carbonara", "Italian", 20));
        dishes.add(new Dish(DISH_COUNTER.incrementAndGet(), "dish_1", "Beef Wellington", "British", 90));
        dishes.add(new Dish(DISH_COUNTER.incrementAndGet(), "dish_2", "Chicken Tikka Masala", "Indian", 45));
        dishes.add(new Dish(DISH_COUNTER.incrementAndGet(), "dish_3", "Sushi Platter", "Japanese", 40));
        dishes.add(new Dish(DISH_COUNTER.incrementAndGet(), "dish_4", "Tacos Al Pastor", "Mexican", 25));
    }
}
