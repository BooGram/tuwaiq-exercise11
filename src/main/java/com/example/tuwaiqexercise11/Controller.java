package com.example.tuwaiqexercise11;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/name")
    public String name() {
        String name = "Abdulkarim";
        return "My name is " + name;
    }

    @GetMapping("/age")
    public String age() {
        double age = 23;
        return "My age is " + age;
    }

    @GetMapping("/check/status")
    public String status() {

        return "Everything is ok";

    }

    @GetMapping("/health")
    public String health() {
        return "Server health is up and running";
    }

    @GetMapping("/names")
    public String[] names() {
        String[] arr = {"Abdulkarim", "Anas", "Saud", "Talal"};
        return arr;
    }
}
