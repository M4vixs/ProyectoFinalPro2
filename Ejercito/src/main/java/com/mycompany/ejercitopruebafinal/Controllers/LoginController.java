package com.mycompany.ejercitopruebafinal.Controllers; // Asegurate que el paquete coincida

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login() {
        // Esto le dice a Spring: "Busca un archivo llamado 'login.html' en la carpeta templates"
        return "login";
    }

    @GetMapping("/")
    public String home() {
        // Redirige al login si entran a la raíz
        return "redirect:/login";
    }
}