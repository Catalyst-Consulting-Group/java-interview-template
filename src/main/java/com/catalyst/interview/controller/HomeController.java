package com.catalyst.interview.controller;

import com.catalyst.interview.repository.WelcomeMessageRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class HomeController {
    private final WelcomeMessageRepository repo;

    public HomeController(WelcomeMessageRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public ModelAndView home() {
        ModelAndView mv = new ModelAndView("home");
        mv.addObject("welcomeMessages", repo.findAll());

        return mv;
    }
}