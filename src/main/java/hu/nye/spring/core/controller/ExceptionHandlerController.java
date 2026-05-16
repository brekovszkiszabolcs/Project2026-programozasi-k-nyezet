package hu.nye.spring.core.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import hu.nye.spring.core.exception.MovieNotFoundException;

@RestControllerAdvice
public class ExceptionHandlerController {

    @ResponseStatus(value = HttpStatus.NOT_FOUND, reason = "Movie not found in the db.")
    @ExceptionHandler(MovieNotFoundException.class)
    public void handleMovieNotFoundException() {
    }
}
