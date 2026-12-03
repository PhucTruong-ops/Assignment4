
package com.example.movie_rating_system.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.movie_rating_system.model.Movie;
import com.example.movie_rating_system.model.Rating;
import com.example.movie_rating_system.repository.MovieRepository;
import com.example.movie_rating_system.repository.RatingRepository;

@Service
public class RatingService {

    private final RatingRepository ratingRepository;
    private final MovieRepository movieRepository;

    public RatingService(
            RatingRepository ratingRepository,
            MovieRepository movieRepository) {

        this.ratingRepository = ratingRepository;
        this.movieRepository = movieRepository;
    }

    // Submit a rating for a movie
    public Rating addRating(Long movieId, Rating rating) {

        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() ->
                    new RuntimeException("Movie not found: " + movieId));

        rating.setMovie(movie);

        return ratingRepository.save(rating);
    }

    // Retrieve all ratings for a movie
    public List<Rating> getRatingsByMovie(Long movieId) {
        return ratingRepository.findByMovie_Id(movieId);
    }

    // Calculate average rating
    public double getAverageRating(Long movieId) {

        List<Rating> ratings = getRatingsByMovie(movieId);

        if (ratings.isEmpty()) {
            return 0.0;
        }

        return ratings.stream()
                .mapToInt(Rating::getRatingValue)
                .average()
                .orElse(0.0);
    }

    // Count ratings for a movie
    public long getRatingCount(Long movieId) {
        return ratingRepository.findByMovie_Id(movieId).size();
    }
}
