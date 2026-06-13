package com.ptit.exercise_02;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(excludeName = {"org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration"})
public class Exercise02Application {

    public static void main(String[] args) {
        SpringApplication.run(Exercise02Application.class, args);
    }

}
