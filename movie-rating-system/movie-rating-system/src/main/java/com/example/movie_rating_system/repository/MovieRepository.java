
package com.example.movie_rating_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.movie_rating_system.model.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {

}

