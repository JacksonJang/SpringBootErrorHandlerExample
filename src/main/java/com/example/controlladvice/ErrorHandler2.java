package com.example.controlladvice;

import org.springframework.core.annotation.Order;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
@Order(2)
public class ErrorHandler2 {
  @ExceptionHandler(Exception.class)
  public String handleException(Exception e) {
    return "ControllerAdvice2 에러가 발생했습니다. : " + e.getMessage();
  }
}
