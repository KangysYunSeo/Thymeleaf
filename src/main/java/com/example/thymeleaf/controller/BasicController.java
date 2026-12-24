package com.example.thymeleaf.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BasicController {
    @GetMapping("/book")
    public String getBook(Model model){
        model.addAttribute("title", "스프링 부트를 알려주마 with 자바");
        model.addAttribute("description", "예제를 통해 공부해보아요");
        return "basic/book";
    }
}
