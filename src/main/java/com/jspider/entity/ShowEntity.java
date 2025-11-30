package com.jspider.entity;


import com.jspider.enums.MovieStatus;
import com.jspider.enums.ShowStatus;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="shows")
public class ShowEntity extends  BaseEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;

    @Column(name="show_time")
   private LocalDate showTime;
    @Column(name="end_time")
   private  LocalDate endTime;

    @ManyToOne
    @JoinColumn(name="movie_id")
  private MovieEntity  movie;

    @ManyToOne
    @JoinColumn(name="audi_id")
  private AuditoriumEntity auditorium;


    @Column(name = "status", length = 20, nullable = false)
    @Enumerated(EnumType.STRING)
    private ShowStatus status;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getShowTime() {
        return showTime;
    }

    public void setShowTime(LocalDate showTime) {
        this.showTime = showTime;
    }

    public LocalDate getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDate endTime) {
        this.endTime = endTime;
    }

    public MovieEntity getMovie() {
        return movie;
    }

    public void setMovie(MovieEntity movie) {
        this.movie = movie;
    }

    public AuditoriumEntity getAuditorium() {
        return auditorium;
    }

    public void setAuditorium(AuditoriumEntity auditorium) {
        this.auditorium = auditorium;
    }

    public ShowStatus getStatus() {
        return status;
    }

    public void setStatus(ShowStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "ShowEntity{" +
                "id=" + id +
                ", showTime=" + showTime +
                ", endTime=" + endTime +
                ", movie=" + movie +
                ", auditorium=" + auditorium +
                ", status=" + status +
                '}';
    }
}
