package com.kiselev.sergey.db.model;

import lombok.Value;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;


import java.time.LocalDate;

@Value
public class User{
  Long id;

  @NotNull(message = "не указан логин")
  @NotBlank(message = "логин не может быть пустым")
  String login;

  @NotNull(message = "не указан пароль")
  @NotBlank(message = "пароль не может быть пустым")
  String password;

  String name;

  @NotNull(message = "не указана дата рождения")
  LocalDate birthday;
}
