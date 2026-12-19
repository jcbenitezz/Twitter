package org.example.twitter.controladores;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


//Siempre lo primero el CONTROLLER
@Controller
public class Principal {

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("saludo", "Hola Murcia!!");
        return "index";
    }
}

