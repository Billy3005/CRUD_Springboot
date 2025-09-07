package com.bao.dailyplan.controllers;

import com.bao.dailyplan.entities.Task;
import com.bao.dailyplan.services.AppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDate;
import java.util.List;

@Controller
public class AppController {

    @Autowired
    private AppService service;

    @GetMapping("/")
    public String viewHomePage(Model model) {
        List<Task> listTasks = service.listAll();
        model.addAttribute("listTasks", listTasks);

        // Lấy danh sách ngày duy nhất từ service
        List<LocalDate> dates = service.getAllDates();
        model.addAttribute("dates", dates);
        return "index";
    }

    @GetMapping("/new")
    public String showNewTaskPage(Model model) {
        Task task = new Task();
        model.addAttribute("task", task);

        List<LocalDate> dates = service.getAllDates();
        model.addAttribute("dates", dates);
        return "newTask";
    }

    @PostMapping("/save")
    public String saveTask(@ModelAttribute("task") Task task) {
        service.save(task);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public ModelAndView showEditTaskPage(@PathVariable(name = "id") int id) {
        ModelAndView mav = new ModelAndView("editTask");
        Task task = service.get(id);
        mav.addObject("task", task);

        List<LocalDate> dates = service.getAllDates();
       mav.addObject("dates", dates);
        return mav;
    }

    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable(name = "id") int id) {
        service.delete(id);
        return "redirect:/";
    }

    @PostMapping("/updateStatus")
    @ResponseBody
    public String updateStatus(@RequestParam Long id, @RequestParam String status) {
        service.updateStatus(id, status);
        return "OK";
    }

    @GetMapping("/tasks/{date}")
    public String getTasksByDate(@PathVariable String date, Model model) {
        LocalDate selectedDate = LocalDate.parse(date);
        List<Task> tasksForDate =service.getTasksByDate(selectedDate);
        List<LocalDate> dates = service.getAllDates();

        model.addAttribute("listTasks", tasksForDate);
        model.addAttribute("dates", dates);
        model.addAttribute("selectedDate", selectedDate);

        return "index";
    }


}