package com.kiselev.sergey.db.repositories;

import java.util.List;
import java.util.Optional;

import com.kiselev.sergey.db.model.User;

public interface UserRepos{
  List<User> getUsers();
  Optional<User> getUser(Long id);
  User addUser(User user);
}
