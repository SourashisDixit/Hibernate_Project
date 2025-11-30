package com.jspider.dao;

import com.jspider.config.DBConfig;
import com.jspider.entity.MovieEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class MovieDaoImp implements MovieDao{
    @Override
    public void addMovie(MovieEntity movieEntity) {
        System.out.println("Adding Movie");
        Session session = DBConfig.getSession();
        Transaction transaction= session.beginTransaction();

        session.persist(movieEntity);
        transaction.commit();
        //logics
        session.close();
    }

    @Override
    public MovieEntity getMovie(Long movieId) {
        System.out.println("Finding Movie by id : "+movieId);
        Session session = DBConfig.getSession();

        Transaction transaction = session.beginTransaction();

        MovieEntity movieEntity = session.find(MovieEntity.class,movieId);

        transaction.commit();

        session.close();

        return movieEntity;
    }

    @Override
    public void updateMovie(Long movieId) {

        System.out.println("Updating Movie by id : "+movieId);
        Session session = DBConfig.getSession();
        //logics
        session.close();
    }

    @Override
    public void deleteMovie(Long movieId) {
        System.out.println("Deleting Movie by id : "+movieId);
        Session session = DBConfig.getSession();
        //logics
        session.close();
    }
}
