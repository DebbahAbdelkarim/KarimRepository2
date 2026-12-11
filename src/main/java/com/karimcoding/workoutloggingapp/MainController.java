package com.karimcoding.workoutloggingapp;

import com.karimcoding.workoutloggingapp.entities.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class MainController {

    DataBase dataBase;
    User loggedInUser = null;

    @GetMapping("/")
    public String landingPage() {
        if (loggedInUser != null){return "redirect:/home";}

        return "landingPage";
    }

    @GetMapping("/home")
    public String home(Model model) {

        model.addAttribute("user_name", loggedInUser.name());
        model.addAttribute("user_email", loggedInUser.email());

        return "home";
    }

    @GetMapping("/login")
    public String logIn(Model model,
                        @RequestParam String email,
                        @RequestParam String password) {


        for (User user: dataBase.getUsers()) {
            if (user.email().equals(email) && user.password().equals(password)) {

                loggedInUser = user;
                return "redirect:home";

            }
        }

        return "error";
    }

    @GetMapping("/signup")
    public String signUp(Model model,
                         @RequestParam String name,
                         @RequestParam String email,
                         @RequestParam String password)

    {return "signUp";}

    @GetMapping("/error")
    public String error() {return "error";}

}