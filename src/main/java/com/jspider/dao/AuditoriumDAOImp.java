package com.jspider.dao;

import com.jspider.config.DBConfig;
import com.jspider.entity.AuditoriumEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class AuditoriumDAOImp implements AuditoriumDAO{
    @Override
    public void addAuditorium(AuditoriumEntity auditoriumEntity) {
        System.out.println("Adding Auditorium..");
        Session session= DBConfig.getSession();
       Transaction transaction= session.beginTransaction();
        session.persist(auditoriumEntity);
        transaction.commit();
        session.close();

    }

    @Override
    public AuditoriumEntity getAuditorium(Long audiId) {

        System.out.println("get the details of Auditorium");
        Session session= DBConfig.getSession();
        Transaction transaction= session.beginTransaction();

        System.out.println("Finding Auditorium  data with id : "+audiId);
        AuditoriumEntity auditoriumEntity=session.find(AuditoriumEntity.class,audiId);

        //System.out.println(auditoriumDAO.);

        transaction.commit();
        session.close();

        return auditoriumEntity;
    }

    @Override
    public void updateAuditorium() {

    }

    @Override
    public void deleteAuditorium() {

    }
}
