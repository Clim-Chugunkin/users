package com.kiselev.sergey.db.controlles;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import com.kiselev.sergey.db.repositories.UserRepos;
import com.kiselev.sergey.db.model.User;

import java.util.List;

import com.kiselev.sergey.db.service.UserService;



@RequiredArgsConstructor
@Slf4j
@RestController
@RequestMapping("/users")
public class UserController{
  private final UserService service;

  @GetMapping
  public List<User> getUsers(){
    return service.getUsers();
  }

  @GetMapping("/{id}")
  public User getUserById(@PathVariable Long id){
    return service.getUser(id).orElse(null);
  }

  @PostMapping
  public User addUser(@RequestBody User user){
    return service.addUser(user);
  }
}
