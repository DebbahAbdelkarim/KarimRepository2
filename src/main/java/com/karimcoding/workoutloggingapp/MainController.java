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
    boolean loggedIn;
    User loggedInUser;

    @GetMapping("/")
    public String landingPage() {
        if (loggedIn){return "home";}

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
                        @RequestParam String name,
                        @RequestParam String email,
                        @RequestParam String password) {

        //I know something is wrong here, but I'm not sure how to fix this method yet.
        //I don't know how to make it stop using the if statement before showing the
        //page because I think that's what makes the error pages show up.
        //Fuck

        for (User user: dataBase.getUsers()) {
            if (       user.email().equals(email)
                    && user.password().equals(password))
            {
                loggedIn = true;
                loggedInUser = user;
                return "home";

            } else {return "error";}
        }

        return "logIn";
    }

    @GetMapping("/signup")
    public String signUp(Model model,
                         @RequestParam String name,
                         @RequestParam String email,
                         @RequestParam String password)

    // Still to do.
    // I think this is the only method that needs to be a post method.

    {return "signUp";}

    @GetMapping("/error")
    public String error() {return "error";}

}