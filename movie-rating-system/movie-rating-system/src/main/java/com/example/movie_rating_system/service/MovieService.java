
package com.example.movie_rating_system.service;

import com.example.movie_rating_system.model.Movie;
import com.example.movie_rating_system.repository.MovieRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    // Constructor injection
    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    // Retrieve all movies
    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    // Retrieve one movie
    public Movie getMovieById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Movie not found with ID: " + id));
    }

    // Add a movie
    public Movie addMovie(Movie movie) {
        return movieRepository.save(movie);
    }

    // Update a movie
    public Movie updateMovie(Long id, Movie updatedMovie) {

        Movie existingMovie = getMovieById(id);

        existingMovie.setTitle(updatedMovie.getTitle());
        existingMovie.setGenre(updatedMovie.getGenre());
        existingMovie.setReleaseDate(updatedMovie.getReleaseDate());

        return movieRepository.save(existingMovie);
    }

    // Delete a movie
    public void deleteMovie(Long id) {
        Movie movie = getMovieById(id);
        movieRepository.delete(movie);
    }
}
