package com.jspider.dao;

import com.jspider.entity.MovieEntity;
import com.jspider.enums.MovieStatus;

public class MovieDaoTests {


    public static void main(String[] args) {
        testAddMovie();
    }

    public static void testAddMovie()
    {
        System.out.println("Testing ADD Movie");
        try {
            MovieDaoImp movieDaoImp = new MovieDaoImp();
            MovieEntity movieEntity=new MovieEntity();
    movieEntity.setTitle("RRR");
    movieEntity.setLanguage("Hindi");
    movieEntity.setDuration(120);
    movieEntity.setCertification("c/p");
    movieEntity.setStatus(MovieStatus.AVAILABLE);

            movieDaoImp.addMovie(movieEntity);
            System.out.println("✅ADD MOVIE Test PASSED");
        }
        catch (Exception ex) {
            System.err.println("❌ADD MOVIE Test FAILED");
        }
    }
}
