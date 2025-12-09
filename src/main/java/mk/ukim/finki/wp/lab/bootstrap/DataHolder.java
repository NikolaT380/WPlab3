package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.repository.ChefRepository;
import mk.ukim.finki.wp.lab.repository.DishRepository;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataHolder {
    public static List<Chef> chefs = new ArrayList<>();
    public static List<Dish> dishes = new ArrayList<>();

    private final ChefRepository chefRepository;
    private final DishRepository dishRepository;

    public DataHolder(ChefRepository chefRepository, DishRepository dishRepository) {
        this.chefRepository = chefRepository;
        this.dishRepository = dishRepository;
    }

    @PostConstruct
    public void init() {
        if (chefRepository.count() == 0) {
            List<Chef> chefList = new ArrayList<>();
            chefList.add(new Chef(null, "Gordon", "Ramsay", "World-renowned chef with 16 Michelin stars", new ArrayList<>()));
            chefList.add(new Chef(null, "Massimo", "Bottura", "Italian chef and restaurateur", new ArrayList<>()));
            chefList.add(new Chef(null, "Dominique", "Crenn", "French chef focused on modern cuisine", new ArrayList<>()));
            chefList.add(new Chef(null, "Ana", "Ros", "Slovenian chef known for seasonal cooking", new ArrayList<>()));
            chefList.add(new Chef(null, "Jose", "Andres", "Spanish-American chef and humanitarian", new ArrayList<>()));

            this.chefRepository.saveAll(chefList);

            List<Dish> dishList = new ArrayList<>();

            dishList.add(new Dish("dish_0", "Pasta Carbonara", "Italian", 20));
            dishList.add(new Dish("dish_1", "Beef Wellington", "British", 90));
            dishList.add(new Dish("dish_2", "Chicken Tikka Masala", "Indian", 45));
            dishList.add(new Dish("dish_3", "Sushi Platter", "Japanese", 40));
            dishList.add(new Dish("dish_4", "Tacos Al Pastor", "Mexican", 25));

            this.dishRepository.saveAll(dishList);
        }
    }
}
