package com.kiselev.sergey.db.exceptions;


import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@Slf4j
@RestControllerAdvice
public class ExceptionApiHandler{

  @ResponseStatus(HttpStatus.NOT_FOUND)
  @ExceptionHandler(ConditionsNotMetExceptions.class)
  public ErrorMessage handleConditionsNotMetException(ConditionsNotMetExceptions ex){
    log.error(ex.getMessage());
    return new ErrorMessage(ex.getMessage(),LocalDateTime.now());
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ErrorMessage handleMethodArgumentNotValidException(MethodArgumentNotValidException exception) {
        String error = exception.getBindingResult().getFieldError().getDefaultMessage();
        log.error(error);
        return new ErrorMessage(error, LocalDateTime.now());
  }
}
