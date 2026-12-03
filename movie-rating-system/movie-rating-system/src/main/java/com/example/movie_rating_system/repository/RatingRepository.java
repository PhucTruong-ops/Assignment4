
package com.example.movie_rating_system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.movie_rating_system.model.Rating;

public interface RatingRepository
        extends JpaRepository<Rating, Long> {

    List<Rating> findByMovie_Id(Long movieId);

}
