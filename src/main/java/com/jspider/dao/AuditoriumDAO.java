package com.jspider.dao;

import com.jspider.entity.AuditoriumEntity;

interface AuditoriumDAO
{
    void addAuditorium(AuditoriumEntity auditoriumEntity);
    AuditoriumEntity getAuditorium(Long audiId);
    void updateAuditorium();
    void deleteAuditorium();
}
