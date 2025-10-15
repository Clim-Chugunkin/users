package com.kiselev.sergey.db.model;

import lombok.Value;

import java.time.LocalDate;

@Value
public class User{
  Long id;
  String login;
  String password;
  String name;
  LocalDate birthday;
}
