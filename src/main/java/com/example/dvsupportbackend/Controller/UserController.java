package com.example.dvsupportbackend.Controller;

import com.example.dvsupportbackend.Model.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @PostMapping
    public String createUser(@RequestBody User user) {
        return "User received: " + user.getName() + ", " + user.getEmail();
    }
}