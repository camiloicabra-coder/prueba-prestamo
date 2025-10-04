package com.prueba.loans_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/loans")
public class TestController {

    @GetMapping("/test-protegido")
    public String testProtegido() {
        return "✅ Acceso concedido al endpoint protegido!";
    }
}
