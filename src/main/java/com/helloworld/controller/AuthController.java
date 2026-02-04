package com.helloworld.controller;


import com.helloworld.dto.RegistrationDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {


    @GetMapping("/register")
    public String showRegistrationPage(Model model) {

        RegistrationDto user = new RegistrationDto();
        model.addAttribute("user", user);

        return "blog/registrationPage.html";

    }
}
