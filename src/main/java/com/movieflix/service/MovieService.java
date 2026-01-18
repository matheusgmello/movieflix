package com.movieflix.service;

import com.movieflix.entity.Category;
import com.movieflix.entity.Movie;
import com.movieflix.entity.Streaming;
import com.movieflix.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepostiroy;
    private final CategoryService categoryService;
    private final StreamingService streamingService;

    public Movie save(Movie movie) {
        movie.setCategories(this.findCategories(movie.getCategories()));
        movie.setStreamings(this.findStreamings(movie.getStreamings()));
        return movieRepostiroy.save(movie);
    }

    public List<Movie> findAll() {
        return movieRepostiroy.findAll();
    }

    public Optional<Movie> findById(Long id) {
        return movieRepostiroy.findById(id);
    }

    public List<Movie> findByCategory(Long categoryId) {
        Category category = Category.builder().id(categoryId).build();
        return movieRepostiroy.findByCategoriesContaining(category);
    }


    public Optional<Movie> update(Long movieId, Movie updatedMovie) {
        Optional<Movie> optMovie = movieRepostiroy.findById(movieId);
        if (optMovie.isPresent()) {

            List<Category> categories = this.findCategories(updatedMovie.getCategories());
            List<Streaming> streamings = this.findStreamings(updatedMovie.getStreamings());


            Movie movie = optMovie.get();
            movie.setTitle(updatedMovie.getTitle());
            movie.setDescription(updatedMovie.getDescription());
            movie.setReleaseDate(updatedMovie.getReleaseDate());
            movie.setRating(updatedMovie.getRating());

            movie.getCategories().clear();
            movie.getCategories().addAll(categories);

            movie.getStreamings().clear();
            movie.getStreamings().addAll(streamings);

            movieRepostiroy.save(movie);

            return Optional.of(movie);
        }
        return Optional.empty();
    }

    public void delete(Long movieId) {
        movieRepostiroy.deleteById(movieId);
    }

    private List<Category> findCategories(List<Category> categories) {
        List<Category> categoriesFound = new ArrayList<>();
        for (Category category : categories) {
            categoryService.getCategoryById(category.getId())
                    .ifPresent(categoriesFound::add);
        }
        return categoriesFound;
    }

    private List<Streaming> findStreamings(List<Streaming> streamings) {
        List<Streaming> streamingsFound = new ArrayList<>();
        for (Streaming streaming : streamings) {
            streamingService.getStreamingById(streaming.getId())
                    .ifPresent(streamingsFound::add);
        }
        return streamingsFound;
    }


}
