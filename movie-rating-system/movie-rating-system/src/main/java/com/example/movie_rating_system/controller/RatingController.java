
package com.example.movie_rating_system.controller;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.movie_rating_system.model.Rating;
import com.example.movie_rating_system.service.RatingService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/ratings")
public class RatingController {

    private final RatingService ratingService;

    public RatingController(RatingService ratingService) {
        this.ratingService = ratingService;
    }

    // Submit a rating
    @PostMapping("/submit/{movieId}")
    public String submitRating(
            @PathVariable Long movieId,
            @Valid @ModelAttribute("rating") Rating rating,
            BindingResult result) {

        if (result.hasErrors()) {
            return "redirect:/movies?ratingError=true";
        }

        ratingService.addRating(movieId, rating);

        return "redirect:/movies";
    }
}
