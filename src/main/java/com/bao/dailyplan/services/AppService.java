package com.bao.dailyplan.services;

import com.bao.dailyplan.entities.Task;
import com.bao.dailyplan.repository.AppRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppService {

    @Autowired
    public AppRepository repo;

    public AppService(AppRepository repo) {
        this.repo = repo;
    }

    public List<Task> listAll() {
        return repo.findAll();
    }

    public void save(Task task) {
        repo.save(task);
    }

    public Task get(long id) {
        return repo.findById(id).get();
    }

    public void delete(long id) {
        repo.deleteById(id);
    }

    // More Service handle
    public void updateStatus(Long id, String status) {
        Task task = repo.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
        task.setStatus(status);
        repo.save(task);
    }

    // thêm method lọc theo ngày
    public List<Task> getTasksByDate(LocalDate date) {
        return repo.findByStartTimeBetween(
                date.atStartOfDay(),
                date.plusDays(1).atStartOfDay()
        );
    }

    // Lấy danh sách các ngày có Task
    public List<LocalDate> getAllDates() {
        List<java.sql.Date> sqlDates = repo.findAllDistinctDates();
        return sqlDates.stream()
                .map(java.sql.Date::toLocalDate)
                .toList();
    }
}

