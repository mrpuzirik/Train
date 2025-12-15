package com.example.train.controller;

import com.example.train.service.TrainScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/trains")
public class TrainController {

    private final TrainScheduleService service;

    @Autowired
    public TrainController(TrainScheduleService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("trains", service.getAll());
        return "trains";
    }

    @GetMapping("/station")
    public String stationForm() {
        return "station-search";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        model.addAttribute("train", service.getById(id));
        return "train-details";
    }

    @GetMapping("/station/schedule")
    public String stationSchedule(@RequestParam String name,
                                  Model model) {
        model.addAttribute("station", name);
        model.addAttribute("schedule",
                service.getScheduleForStation(name));
        return "station-schedule";
    }
}
