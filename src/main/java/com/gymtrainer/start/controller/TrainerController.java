package com.gymtrainer.start.controller;

import com.gymtrainer.start.model.Trainer;
import com.gymtrainer.start.repository.TrainerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/trainers")
public class TrainerController {

    @Autowired
    private TrainerRepository repo;

    @GetMapping
    public List<Trainer> getAll()
    {
        return repo.findAll();
    }
}
