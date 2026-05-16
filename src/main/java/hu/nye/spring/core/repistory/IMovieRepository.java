package hu.nye.spring.core.repistory;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import hu.nye.spring.core.entity.MovieEntity;

@Repository
public interface IMovieRepository extends CrudRepository<MovieEntity, Long> {
}
