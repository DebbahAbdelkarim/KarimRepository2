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

    @GetMapping("/")
    public String landingPage(Model model, HttpSession session) {
        if (session.getAttribute("loggedInUser") != null){

            return "redirect:/home";
        }

        return "landingPage";
    }

    @GetMapping("/home")
    public String home(Model model, HttpSession session) {


        User loggedInUser = (User) session.getAttribute("loggedInUser");

        if (loggedInUser == null) {
            return "redirect:/logIn";
        }
        model.addAttribute("name", loggedInUser.name());
        return "home";
    }

    @GetMapping("/logIn")
    public String showLoginPage() {
        return "logIn";
    }

    @PostMapping("/logIn")
    public String processLogin(Model model,
                               HttpSession session,
                               @RequestParam String email,
                               @RequestParam String password) {

        for (User user: dataBase.getUsers()) {
            if (user.email().equals(email) && user.password().equals(password)) {

                session.setAttribute("loggedInUser", user);
                return "redirect:/home";
            }
        }

        return "loginError";
    }

    @GetMapping("/workout")
    public String showWorkout(){

        // Logic for retrieving the user's workouts from the workout dataBase goes here

        return "workout";
    }

    @GetMapping("/signUp")
    public String showSignUpPage() {
        return "signUp";
    }

    @PostMapping("/signUp")
    public String processSignUp(Model model,
                         HttpSession session,
                         @RequestParam String name,
                         @RequestParam String email,
                         @RequestParam String password) {

        User user = new User(name, email, password);

        dataBase.users.add(user);
        session.setAttribute("loggedInUser", user);
        model.addAttribute("name", user.name());

        return "home";
    }

    @GetMapping("/logOut")
    public String logout(Model model, HttpSession session){

        session.invalidate();

        return "redirect:/";
    }

    @GetMapping("/error")
    public String error() {return "loginError";}
}