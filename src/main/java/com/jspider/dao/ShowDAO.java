package com.jspider.dao;

import com.jspider.entity.ShowEntity;

interface ShowDAO {
    void addShow(ShowEntity showEntity);
    void getShow(Long id);
    void updateShow();
    void deleteShow();

}
