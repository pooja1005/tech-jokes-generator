package com.pooja.jokes.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pooja.jokes.model.Joke;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class JokeService {

    private final List<Joke> jokes;

    public JokeService() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        jokes = mapper.readValue(
                new ClassPathResource("jokes.json").getInputStream(),
                new TypeReference<List<Joke>>() {}
        );
    }

    public Joke getRandomJoke(String category) {
        List<Joke> filtered = category == null ? jokes :
                jokes.stream().filter(j -> j.getCategory().equalsIgnoreCase(category))
                        .collect(Collectors.toList());

        if (filtered.isEmpty()) {
            return new Joke("0", "general", "No jokes found for this category 😅");
        }

        return filtered.get(new Random().nextInt(filtered.size()));
    }
}
