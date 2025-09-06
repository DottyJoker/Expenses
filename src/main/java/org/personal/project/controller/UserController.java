package org.personal.project.controller;

import org.personal.project.entities.User;
import org.personal.project.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    UserService userService;

    @GetMapping("/addUser")
    public boolean addUser(){
        User user = new User();
        user.setFirstName("Hasan");
        user.setLastName("Usmanov");
        user.setEmail("hasannyc1@gmail.com");
        user.setPass("someRandomPassword") ;
        return userService.addUser(user);
    }
}
