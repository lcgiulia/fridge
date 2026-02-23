package dev.java10x.Fridge.service;

import dev.java10x.Fridge.model.Food;
import dev.java10x.Fridge.repository.FoodRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodService {

    private final FoodRepository foodRepository;

    public FoodService(FoodRepository foodRepository) { // injetou depend. via construtor
        this.foodRepository = foodRepository;
    }
    //LISTAR as foods
    public List<Food> getAll() {return foodRepository.findAll();}
    //CRIAR comidas
    public Food save(Food food) {return foodRepository.save(food);}
    //DELETA
    public void delete(Long id){foodRepository.deleteById(id);}

}
