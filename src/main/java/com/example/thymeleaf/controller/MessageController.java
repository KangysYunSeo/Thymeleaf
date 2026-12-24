package com.example.thymeleaf.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MessageController {

    @GetMapping("/message/basic")
    public String message() {
        return "message/message-basic";
    }

    @GetMapping("/message/customer")
    public String getMessageCustomer(Model model){
        model.addAttribute("name", "한코미디어");
        model.addAttribute("phone", "02-1234-6794");
        return "message/message-customer";
    }
}
