package hu.nye.spring.core.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import hu.nye.spring.core.entity.MovieEntity;
import hu.nye.spring.core.exception.MovieNotFoundException;
import hu.nye.spring.core.repistory.IMovieRepository;
import hu.nye.spring.core.request.MovieRequest;
import lombok.SneakyThrows;

@Service
public class MovieService implements IMovieService {

    @Autowired
    private IMovieRepository movieRepository;

    @Override
    public MovieEntity saveMovie(MovieRequest movieRequest) {
        MovieEntity movieEntity = MovieEntity.builder()
                .title(movieRequest.getTitle())
                .director(movieRequest.getDirector())
                .duration(movieRequest.getDuration())
                .build();
        return movieRepository.save(movieEntity);
    }

    @Override
    @SneakyThrows
    public MovieEntity getMovieById(Long id) {
        return movieRepository.findById(id).orElseThrow(MovieNotFoundException::new);
    }

    @Override
    @SneakyThrows
    public MovieEntity updateMovie(Long id, MovieRequest movieRequest) {
        MovieEntity movieEntity = movieRepository.findById(id).orElseThrow(MovieNotFoundException::new);
        movieEntity.setTitle(movieRequest.getTitle());
        movieEntity.setDirector(movieRequest.getDirector());
        movieEntity.setDuration(movieRequest.getDuration());
        return movieRepository.save(movieEntity);
    }

    @Override
    public void deleteMovieById(Long id) {
        movieRepository.deleteById(id);
    }
}
