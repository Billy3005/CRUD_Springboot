package com.bao.dailyplan.repository;

import com.bao.dailyplan.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository; //import interface của JPA
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


@Repository
public interface AppRepository extends JpaRepository<Task, Long> {
    @Query("SELECT t FROM Task t WHERE t.startTime >= :start AND t.startTime < :end")
    List<Task> findByStartTimeBetween(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );

    @Query("SELECT DISTINCT DATE(t.startTime) FROM Task t ORDER BY DATE(t.startTime) DESC")
    List<java.sql.Date> findAllDistinctDates();
}