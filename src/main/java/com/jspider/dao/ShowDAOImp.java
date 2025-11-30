package com.jspider.dao;

import com.jspider.config.DBConfig;
import com.jspider.entity.ShowEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ShowDAOImp implements ShowDAO{
    @Override
    public void addShow(ShowEntity showEntity) {

        System.out.println("Adding show..");
        Session session= DBConfig.getSession();
        Transaction transaction= session.beginTransaction();
        session.persist(showEntity);
        transaction.commit();
        session.close();
    }

    @Override
    public void getShow(Long showid) {

    }

    @Override
    public void updateShow() {

    }

    @Override
    public void deleteShow() {

    }
}
