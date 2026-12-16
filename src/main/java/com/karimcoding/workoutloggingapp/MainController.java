package com.karimcoding.workoutloggingapp;

import com.karimcoding.workoutloggingapp.entities.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import jakarta.servlet.http.HttpSession;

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

        if (loggedInUser == null) {
            return "redirect:/login";
        }

        return "home";
    }

    @GetMapping("/logIn")
    public String showLoginPage() {
        return "logIn";
    }

    @PostMapping("/logIn")
    public String processLogin(Model model,
                               @RequestParam String email,
                               @RequestParam String password) {

        for (User user: dataBase.getUsers()) {
            if (user.email().equals(email) && user.password().equals(password)) {

                loggedInUser = user;
            }
        }

        model.addAttribute("name", loggedInUser.name());
        return "redirect:/home";
    }

    @GetMapping("/signUp")
    public String showSignUpPage() {
        return "signUp";
    }

    @PostMapping("/signUp")
    public String processSignUp(Model model,
                         @RequestParam String name,
                         @RequestParam String email,
                         @RequestParam String password) {

        dataBase.users.add(new User(name, email, password));

        return "signUp";
    }

    @GetMapping("/logOut")
    public String logout(Model model){

        loggedInUser = null;

        return "redirect:/";
    }

    @GetMapping("/error")
    public String error() {return "error";}
}