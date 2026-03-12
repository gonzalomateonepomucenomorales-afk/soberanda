package com.soberainda.demo.interfaces.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/slides")
public class SlideController {

    @GetMapping
    public String test() {
        return "API funcionando correctamente";
    }
}
