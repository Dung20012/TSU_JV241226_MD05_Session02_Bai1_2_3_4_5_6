package com.ra.Session_02.service;

import com.ra.Session_02.model.Movie;
import com.ra.Session_02.model.MovieDTO;
import com.ra.Session_02.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class MovieService {
    @Autowired
    private MovieRepository movieRepository;

    public Page<Movie> findAll(Pageable pageable) {
        return movieRepository.findAll(pageable);
    }

    public boolean existsByTitle(String title) {
        long countTitle = movieRepository.countByTitle(title);
        return countTitle > 0;
    }

    public Movie addMovie(MovieDTO movieDTO) {
        Movie movie = convertMovieDTOToMovie(movieDTO);
        return movieRepository.save(movie);
    }

    public Movie updateMovie(MovieDTO movieDTO, long id) {
        Movie movie = convertMovieDTOToMovie(movieDTO);
        movie.setId(id);
        return movieRepository.save(movie);
    }

    public Movie findById(long id) {
        return movieRepository.findById(id).orElse(null);
    }

    public boolean deleteById(long id) {
        Movie movie = findById(id);
        if (movie != null) {
            movieRepository.delete(movie);
            return true;
        }else {
            return false;
        }
    }

    public Movie convertMovieDTOToMovie(MovieDTO movieDTO) {
        Movie movie = new Movie();
        movie.setTitle(movieDTO.getTitle());
        movie.setDirector(movieDTO.getDirector());
        movie.setReleaseDate(movieDTO.getReleaseDate());
        movie.setRating(movieDTO.getRating());
        return movie;
    }
}
