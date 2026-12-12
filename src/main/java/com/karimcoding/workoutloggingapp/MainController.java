package com.karimcoding.workoutloggingapp;

import com.karimcoding.workoutloggingapp.entities.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class MainController {

    private final DataBase dataBase;
    private User loggedInUser = null;

    @GetMapping("/")
    public String landingPage() {
        if (loggedInUser != null){return "redirect:/home";}

        return "landingPage";
    }

    @GetMapping("/home")
    public String home(Model model) {

        if (loggedInUser != null) {
            model.addAttribute("user_name", loggedInUser.name());
            model.addAttribute("user_email", loggedInUser.email());
        }
        return "home";
    }

    @PostMapping("/logIn")
    public String processLogin(@RequestParam String email,
                               @RequestParam String password) {

        for (User user: dataBase.getUsers()) {
            if (user.email().equals(email) && user.password().equals(password)) {

                loggedInUser = user;
                return "redirect:/home";
            }
        }
        return "login";
    }

    @GetMapping("/logIn")
    public String showLoginPage() {
        return "logIn";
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