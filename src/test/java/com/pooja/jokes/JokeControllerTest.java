package com.pooja.jokes;

import com.pooja.jokes.controller.JokeController;
import com.pooja.jokes.model.Joke;
import com.pooja.jokes.service.JokeService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.when;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(MockitoExtension.class)
class JokeControllerTest {

    @Mock
    private JokeService jokeService;

    @InjectMocks
    private JokeController jokeController;

    @Test
    void shouldReturnJoke() {
        // Arrange
        Joke mockJoke = new Joke("1", "tech", "Why do Java developers wear glasses? Because they can’t C#!");
        when(jokeService.getRandomJoke("tech")).thenReturn(mockJoke);

        // Act
        Joke result = jokeController.getRandomJoke("tech");

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.getContent()).contains("Java developers");
    }
}
