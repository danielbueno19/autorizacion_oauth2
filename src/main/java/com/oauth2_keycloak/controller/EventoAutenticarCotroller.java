package com.oauth2_keycloak.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/autentication")
public class EventoAutenticarCotroller {

    @GetMapping("/admin")
    public String autenticacionRolAdmin(){
        return "Autenticacion Keycloak - ADMIN";
    }

    @GetMapping("/user")
    public String autenticacionRolUser(){
        return "Autenticacion Keycloak - USER";
    }
}
