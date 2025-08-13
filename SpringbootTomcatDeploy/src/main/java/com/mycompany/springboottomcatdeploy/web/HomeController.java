package com.mycompany.springboottomcatdeploy.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class HomeController {

    @GetMapping
    public String index(Model model) {
        model.addAttribute("title", "Đóng gói & triển khai Spring Boot trên Tomcat");
        return "index";
    }

    @GetMapping("about")
    public String about(Model model) {
        model.addAttribute("title", "Giới thiệu dự án");
        return "about";
    }

    @GetMapping("deploy")
    public String deploy(Model model) {
        model.addAttribute("title", "Hướng dẫn đóng gói & triển khai (WAR)");
        return "deploy";
    }
}
