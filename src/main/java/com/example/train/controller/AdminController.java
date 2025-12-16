package com.example.train.controller;

import com.example.train.model.RouteStop;
import com.example.train.model.TrainSchedule;
import com.example.train.service.TrainScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/trains")
public class AdminController {

    @Autowired
    private TrainScheduleService service;

    @GetMapping
    public String adminList(Model model) {
        model.addAttribute("trains", service.getAll());
        return "admin-trains";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("train", new TrainSchedule());
        return "admin-train-form";
    }

    @PostMapping
    public String save(@ModelAttribute TrainSchedule train) {
        service.save(train);
        return "redirect:/admin/trains";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("train", service.getById(id));
        return "admin-train-form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @ModelAttribute TrainSchedule train) {
        service.update(id, train);
        return "redirect:/admin/trains";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/admin/trains";
    }

    @GetMapping("/{id}/route")
    public String routeForm(@PathVariable Long id, Model model) {
        model.addAttribute("train", service.getById(id));
        model.addAttribute("stop", new RouteStop());
        return "admin-route";
    }

    @PostMapping("/{id}/route")
    public String addStop(@PathVariable Long id,
                          @ModelAttribute RouteStop stop,
                          Model model) {
        try {
            service.addStop(id, stop);
            return "redirect:/admin/trains/" + id + "/route";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("train", service.getById(id));
            model.addAttribute("stop", stop);
            model.addAttribute("error", ex.getMessage());
            return "admin-route";
        }
    }

    @PostMapping("/{id}/route/clear")
    public String clearRoute(@PathVariable Long id) {
        service.clearRoute(id);
        return "redirect:/admin/trains/" + id + "/route";
    }
}
