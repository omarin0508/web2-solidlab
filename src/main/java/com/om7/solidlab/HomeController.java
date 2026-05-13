package com.om7.solidlab;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/s")
    public String s() {
        return "s";
    }

    @GetMapping("/o")
    public String o() {
        return "o";
    }

    @GetMapping("/l")
    public String l() {
        return "l";
    }

    @GetMapping("/i")
    public String i() {
        return "i";
    }

    @GetMapping("/d")
    public String d() {
        return "d";
    }
}