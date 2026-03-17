package com.github.cainamott.schoolApp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class GenericSchoolController {

    @GetMapping("/webhook/studentAdded/{name}")
    public @ResponseBody String studentAdded(@PathVariable String name){
        System.out.println("Student name" + name);
        return "Webhook received";
    }
}
