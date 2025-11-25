package com.example.sync_finance.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class LandingController {

    @GetMapping("/splash")
    public String splash() {
        return "splash";
    }

     @GetMapping("/welcome")
    public String welcome() {
        return "welcome";
    }


}
