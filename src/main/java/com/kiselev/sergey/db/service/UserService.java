package com.kiselev.sergey.db.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Optional;

import java.util.List;

import org.springframework.stereotype.Service;

import com.kiselev.sergey.db.model.User;
import com.kiselev.sergey.db.repositories.UserRepos;

import com.kiselev.sergey.db.exceptions.ConditionsNotMetExceptions;


@RequiredArgsConstructor
@Slf4j
@Service
public class UserService{

  private final UserRepos repos;

  public List<User> getUsers(){
    return repos.getUsers();
  }

  public User getUser(Long id) throws ConditionsNotMetExceptions{
    return repos.getUser(id).orElseThrow(() -> new ConditionsNotMetExceptions("нет такого пользователя"));
  }

  public User addUser(User user){
    return repos.addUser(user);
  }

}
