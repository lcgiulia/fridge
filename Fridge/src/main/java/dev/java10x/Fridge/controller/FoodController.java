package dev.java10x.Fridge.controller;

import dev.java10x.Fridge.model.Food;
import dev.java10x.Fridge.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // java sabe que tudo aqui é um controller
@RequestMapping("/food") // mapear as rotas do controller
public class FoodController {


    private final FoodService foodService; // injeção de dependencia (agora o controller sabe que o service existe )

    public FoodController(FoodService foodService) { // com o construtor é possível injetar a dependencia
        this.foodService = foodService;
    }

    @GetMapping // pega a rota de informações
    public List<Food> getAll() {
        return foodService.getAll();}//mostrar todas as comidas cadastradas

    @PostMapping // requisição p mandar infos
    public Food create(@RequestBody Food food) {return foodService.save(food);}//pede p mandar no corpo da requisição, os requisitos da model



}


