package hu.nye.spring.core.service;

import hu.nye.spring.core.entity.MovieEntity;
import hu.nye.spring.core.request.MovieRequest;

public interface IMovieService {

    MovieEntity saveMovie(MovieRequest movieRequest);

    MovieEntity getMovieById(Long id);

    MovieEntity updateMovie(Long id, MovieRequest movieRequest);

    void deleteMovieById(Long id);
}
