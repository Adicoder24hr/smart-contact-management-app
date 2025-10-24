package com.scm.scm20.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class PageController {
    @RequestMapping("/home")
    public String home(Model model){
        System.out.println("home page handler");

        // sending data to view
        model.addAttribute("myname", "Aditya Bhalerao");
        model.addAttribute("githubrepo", "https://github.com");
        model.addAttribute("youtube", "https://www.youtube.com");
        return "home";
    }

    @RequestMapping("/about")
    public String about(Model model){
        model.addAttribute("isLogin", true);
        System.out.println("about page loading...");
        return "about";
    }

    @RequestMapping("/services")
    public String services(){
        System.out.println("services page loading...");
        return "services";
    }
}
