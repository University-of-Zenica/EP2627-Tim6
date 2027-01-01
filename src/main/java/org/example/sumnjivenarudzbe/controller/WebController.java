package org.example.sumnjivenarudzbe.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @GetMapping("/login")
    public String prikaziLogin(){
        return "login";
    }
}