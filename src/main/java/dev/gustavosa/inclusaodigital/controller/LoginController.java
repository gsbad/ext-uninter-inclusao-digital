package dev.gustavosa.inclusaodigital.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/admin/entrar")
    public String login() {
        return "admin/entrar";
    }
}
