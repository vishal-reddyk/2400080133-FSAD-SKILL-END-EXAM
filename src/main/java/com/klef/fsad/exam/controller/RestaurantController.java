package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.klef.fsad.exam.model.Restaurant;
import com.klef.fsad.exam.service.RestaurantService;

@RestController
@RequestMapping("/restaurant")
public class RestaurantController 
{
    @Autowired
    private RestaurantService service;

    @PostMapping("/add")
    public String addRestaurant(@RequestBody Restaurant r) 
    {
        return service.addRestaurant(r);
    }

    @GetMapping("/viewall")
    public List<Restaurant> viewAllRestaurants() 
    {
        return service.viewAllRestaurants();
    }
}