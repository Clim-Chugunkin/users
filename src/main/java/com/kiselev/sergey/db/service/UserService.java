package com.kiselev.sergey.db.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Optional;

import java.util.List;

import org.springframework.stereotype.Service;

import com.kiselev.sergey.db.model.User;
import com.kiselev.sergey.db.repositories.UserRepos;


@RequiredArgsConstructor
@Slf4j
@Service
public class UserService{

  private final UserRepos repos;

  public List<User> getUsers(){
    return repos.getUsers();
  }

  public Optional<User> getUser(Long id){
    return repos.getUser(id);
  }

  public User addUser(User user){
    return repos.addUser(user);
  }

}
