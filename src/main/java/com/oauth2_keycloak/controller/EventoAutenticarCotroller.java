package com.oauth2_keycloak.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/autentication")
public class EventoAutenticarCotroller {

    @GetMapping("/admin")
    @PreAuthorize("hasRole('admin_client_role')")
    public String autenticacionRolAdmin(){
        return "Autenticacion Keycloak - ADMIN";
    }

    @GetMapping("/user")
    @PreAuthorize("hasRole('user_client_role') or hasRole('admin_client_role')")
    public String autenticacionRolUser(){
        return "Autenticacion Keycloak - USER";
    }
}
