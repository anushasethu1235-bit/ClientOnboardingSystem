package com.productenrolment.Controller;

import com.productenrolment.Entity.User;
import com.productenrolment.Service.UserService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {

        this.userService = userService;
    }

    @PostMapping
    //http://localhost:8080/api/users
    public User createUser(@RequestBody User user) {

        return userService.saveUser(user);
    }

    @GetMapping
    //http://localhost:8080/api/users
    public List<User> getAllUsers() {

        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {

        return userService.getUserById(id);
    }

    @DeleteMapping("/{id}")
    //http://localhost:8080/api/users/1
    public String deleteUser(@PathVariable Long id) {
        return userService.deleteUser(id);
    }
}
