package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

import com.klef.fsad.exam.model.Restaurant;
import com.klef.fsad.exam.repository.RestaurantRepository;

@Service
public class RestaurantServiceImpl implements RestaurantService 
{
    @Autowired
    private RestaurantRepository repo;

    @Override
    public String addRestaurant(Restaurant r) 
    {
        repo.save(r);
        return "Restaurant Added Successfully";
    }

    @Override
    public List<Restaurant> viewAllRestaurants() 
    {
        return repo.findAll();
    }
}