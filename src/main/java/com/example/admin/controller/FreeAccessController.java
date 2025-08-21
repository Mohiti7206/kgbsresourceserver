package com.example.admin.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FreeAccessController {


    @GetMapping("/info")
    public String info() {
        return "✅ Publicly accessible /info endpoint — no role required";
    }

    @GetMapping("/status")
    public String status() {
        return "✅ Publicly accessible /status endpoint — no role required";
    }
}
