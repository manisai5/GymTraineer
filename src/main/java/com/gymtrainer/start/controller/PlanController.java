package com.gymtrainer.start.controller;

import com.gymtrainer.start.model.Plan;
import com.gymtrainer.start.repository.PlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/plans")
public class PlanController {

    @Autowired
    private PlanRepository repo;

    @GetMapping
    public List<Plan> getPlans()
    {
        return repo.findAll();
    }
}
