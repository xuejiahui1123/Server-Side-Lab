package com.stu.hellosever;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController

public class HelloController {
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello Spring Boot! This is my first server API.";
    }
}
