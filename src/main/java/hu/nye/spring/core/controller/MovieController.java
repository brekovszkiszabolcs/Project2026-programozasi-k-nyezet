package hu.nye.spring.core.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import hu.nye.spring.core.entity.MovieEntity;
import hu.nye.spring.core.request.MovieRequest;
import hu.nye.spring.core.service.IMovieService;
import jakarta.validation.Valid;

@RestController
public class MovieController {

    @Autowired
    private IMovieService movieService;

    @PostMapping("/movies")
    public MovieEntity saveMovie(@RequestBody @Valid MovieRequest request) {
        return movieService.saveMovie(request);
    }

    @GetMapping("/movies/{id}")
    public MovieEntity getMovie(@PathVariable("id") Long id) {
        return movieService.getMovieById(id);
    }

    @PutMapping("/movies/{id}")
    public MovieEntity updateMovie(@PathVariable("id") Long id, @RequestBody @Valid MovieRequest request) {
        return movieService.updateMovie(id, request);
    }

    @DeleteMapping("/movies/{id}")
    public void deleteMovie(@PathVariable("id") Long id) {
        movieService.deleteMovieById(id);
    }
}
