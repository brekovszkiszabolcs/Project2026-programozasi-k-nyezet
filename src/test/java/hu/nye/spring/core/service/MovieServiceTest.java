package hu.nye.spring.core.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import hu.nye.spring.core.entity.MovieEntity;
import hu.nye.spring.core.exception.MovieNotFoundException;
import hu.nye.spring.core.repistory.IMovieRepository;
import hu.nye.spring.core.request.MovieRequest;

@ExtendWith(MockitoExtension.class)
class MovieServiceTest {

    @Mock
    private IMovieRepository movieRepository;

    @InjectMocks
    private MovieService movieService;

    private MovieRequest testRequest;
    private MovieEntity testEntity;

    @BeforeEach
    void setUp() {
        testRequest = MovieRequest.builder()
                .title("A Keresztapa")
                .director("Francis Ford Coppola")
                .duration(175)
                .build();

        testEntity = MovieEntity.builder()
                .id(1L)
                .title("A Keresztapa")
                .director("Francis Ford Coppola")
                .duration(175)
                .build();
    }

    @Test
    void testSaveMovie() {
        when(movieRepository.save(any(MovieEntity.class))).thenReturn(testEntity);

        MovieEntity result = movieService.saveMovie(testRequest);

        assertNotNull(result);
        assertEquals("A Keresztapa", result.getTitle());
        verify(movieRepository, times(1)).save(any(MovieEntity.class));
    }

    @Test
    void testGetMovieById_Success() {
        when(movieRepository.findById(1L)).thenReturn(Optional.of(testEntity));

        MovieEntity result = movieService.getMovieById(1L);

        assertEquals(1L, result.getId());
        assertEquals("Francis Ford Coppola", result.getDirector());
    }

    @Test
    void testGetMovieById_NotFound() {
        when(movieRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(MovieNotFoundException.class, () -> movieService.getMovieById(99L));
    }

    @Test
    void testUpdateMovie() {
        when(movieRepository.findById(1L)).thenReturn(Optional.of(testEntity));
        when(movieRepository.save(any(MovieEntity.class))).thenReturn(testEntity);

        MovieRequest updateRequest = MovieRequest.builder()
                .title("A Keresztapa II")
                .director("Francis Ford Coppola")
                .duration(202)
                .build();

        MovieEntity result = movieService.updateMovie(1L, updateRequest);

        assertEquals("A Keresztapa II", result.getTitle());
        verify(movieRepository, times(1)).save(any(MovieEntity.class));
    }

    @Test
    void testDeleteMovieById() {
        doNothing().when(movieRepository).deleteById(1L);

        movieService.deleteMovieById(1L);

        verify(movieRepository, times(1)).deleteById(1L);
    }
}
