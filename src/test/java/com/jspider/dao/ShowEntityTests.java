package com.jspider.dao;

import com.jspider.entity.AuditoriumEntity;
import com.jspider.entity.MovieEntity;
import com.jspider.entity.ShowEntity;
import com.jspider.enums.MovieStatus;
import com.jspider.enums.ShowStatus;

import java.time.LocalDate;

public class ShowEntityTests {
    public static void main(String[] args) {
        addShows();
    }

    public static void addShows(){
        try {
            ShowDAOImp showDAOImp = new ShowDAOImp();
            ShowEntity showEntity = new ShowEntity();
            AuditoriumDAOImp auditoriumDAOImp=new AuditoriumDAOImp();

            showEntity.setShowTime(LocalDate.now());
            showEntity.setEndTime(LocalDate.now());
            showEntity.setStatus(ShowStatus.OPEN);

            AuditoriumEntity auditoriumEntity = auditoriumDAOImp.getAuditorium(1l);
            showEntity.setAuditorium(auditoriumEntity);//link audi to show

             MovieDaoImp movieDaoImp=new MovieDaoImp();
            MovieEntity movieEntity = movieDaoImp.getMovie(1l);
            showEntity.setMovie(movieEntity);//link movie to show

           showDAOImp.addShow(showEntity);
            System.out.println("✅ADD Show Test PASSED");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("❌ADD Auditorium Test FAILED");
        }
    }
}
