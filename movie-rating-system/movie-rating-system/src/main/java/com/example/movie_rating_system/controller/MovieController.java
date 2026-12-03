
package com.example.movie_rating_system.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.movie_rating_system.model.Movie;
import com.example.movie_rating_system.service.MovieService;
import com.example.movie_rating_system.service.RatingService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;
    private final RatingService ratingService;

    public MovieController(
            MovieService movieService,
            RatingService ratingService) {

        this.movieService = movieService;
        this.ratingService = ratingService;
    }

    // Display all movies and their average ratings
    @GetMapping
    public String getAllMovies(Model model) {

        var movies = movieService.getAllMovies();

        Map<Long, Double> averageRatings = new HashMap<>();
        Map<Long, Long> ratingCounts = new HashMap<>();

        for (Movie movie : movies) {
            averageRatings.put(
                movie.getId(),
                ratingService.getAverageRating(movie.getId())
            );

            ratingCounts.put(
                movie.getId(),
                ratingService.getRatingCount(movie.getId())
            );
        }

        model.addAttribute("movies", movies);
        model.addAttribute("averageRatings", averageRatings);
        model.addAttribute("ratingCounts", ratingCounts);

        return "movies";
    }

    // Display add movie form
    @GetMapping("/new")
    public String showAddMovieForm(Model model) {
        model.addAttribute("movie", new Movie());
        return "add-movie";
    }

    // Save a new movie
    @PostMapping("/save")
    public String saveMovie(
            @Valid @ModelAttribute("movie") Movie movie,
            BindingResult result) {

        if (result.hasErrors()) {
            return "add-movie";
        }

        movieService.addMovie(movie);
        return "redirect:/movies";
    }

    // Display edit movie form
    @GetMapping("/edit/{id}")
    public String showEditForm(
            @PathVariable Long id, Model model) {

        model.addAttribute("movie", movieService.getMovieById(id));
        return "edit-movie";
    }

    // Update movie
    @PostMapping("/update/{id}")
    public String updateMovie(
            @PathVariable Long id,
            @Valid @ModelAttribute("movie") Movie movie,
            BindingResult result) {

        if (result.hasErrors()) {
            return "edit-movie";
        }

        movieService.updateMovie(id, movie);
        return "redirect:/movies";
    }

    // Delete movie
    @PostMapping("/delete/{id}")
    public String deleteMovie(@PathVariable Long id) {
        movieService.deleteMovie(id);
        return "redirect:/movies";
    }
}
