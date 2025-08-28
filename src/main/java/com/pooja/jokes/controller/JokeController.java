package com.pooja.jokes.controller;

import com.pooja.jokes.model.Joke;
import com.pooja.jokes.service.JokeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jokes")
public class JokeController {

    private final JokeService jokeService;

    public JokeController(JokeService jokeService) {
        this.jokeService = jokeService;
    }

    @GetMapping("/random")
    public Joke getRandomJoke(@RequestParam(required = false) String category) {
        return jokeService.getRandomJoke(category);
    }
}
