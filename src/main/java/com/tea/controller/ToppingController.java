package com.tea.controller;

import com.tea.entity.Topping;
import com.tea.service.ToppingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/topping")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ToppingController {

    private final ToppingService toppingService;

    @GetMapping("/list")
    public List<Topping> getToppingList() {
        return toppingService.getAllToppings();
    }
}