package br.com.thnocard.gof_java.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

    @GetMapping // Mapeando o metodo!!
    public String welcomeMessage() {
        return "<h1> Welcome to My Spring Boot Web API </h1>" +
                "With Parttern Projects like 'GoF'.";
    }

}