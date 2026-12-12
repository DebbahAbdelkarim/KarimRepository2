package com.karimcoding.workoutloggingapp;

import com.karimcoding.workoutloggingapp.entities.User;
import lombok.Getter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.List;

@Configuration
@Component
public class DataBase {
    @Getter
    List<User> users = List.of(
            new User("Adel","firstUser@gmail.com", "123"),
            new User("Bachir","secondUser@gmail.com" , "456"),
            new User("Chihab","thirdUser@gmail.com" , "789")
    );
}