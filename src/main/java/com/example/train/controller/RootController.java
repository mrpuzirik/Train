package com.example.train.controller;

import com.example.train.service.TrainScheduleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RootController {

    private final TrainScheduleService service;

    public RootController(TrainScheduleService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String root(Model model) {
        model.addAttribute("trains", service.getAll());
        return "trains";
    }

    @GetMapping("/admin")
    public String adminHome(Model model) {
        model.addAttribute("trains", service.getAll());
        return "admin-trains";
    }
}
