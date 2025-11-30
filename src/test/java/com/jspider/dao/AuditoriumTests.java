package com.jspider.dao;

import com.jspider.entity.AuditoriumEntity;
import com.jspider.entity.MovieEntity;
import com.jspider.enums.MovieStatus;

public class AuditoriumTests {
    public static void main(String[] args) {
        addAuditorium();
    }

    public static void addAuditorium(){
        try {
          AuditoriumDAOImp auditoriumDAOImp=new AuditoriumDAOImp();
            AuditoriumEntity auditoriumEntity=new AuditoriumEntity();
            auditoriumEntity.setName("c.p");
            auditoriumEntity.setSeatRows(20);
            auditoriumEntity.setSeatCols(10);

            auditoriumDAOImp.addAuditorium(auditoriumEntity);
            System.out.println("✅ADD Auditorium Test PASSED");
        }
        catch (Exception ex) {
            ex.printStackTrace();
            System.err.println("❌ADD Auditorium Test FAILED");
        }

    }


    public static void getAuditorium(Long audiId){
        try {
            AuditoriumDAOImp auditoriumDAOImp=new AuditoriumDAOImp();
            AuditoriumEntity auditoriumEntity=new AuditoriumEntity();



            auditoriumDAOImp.addAuditorium(auditoriumEntity);
            System.out.println("✅ADD Auditorium Test PASSED");
        }
        catch (Exception ex) {
            ex.printStackTrace();
            System.err.println("❌ADD Auditorium Test FAILED");
        }

    }
}
