package com.example.controlladvice;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExceptionHandlerController {

  @GetMapping("/exceptionHandler")
  public String exceptionHandler() {
    try {
      throw new IllegalArgumentException("IllegalArgument 에러");
    } catch (Exception e) {
      return "여기서 동작해요";
    }
  }

  @ExceptionHandler(IllegalArgumentException.class)
  public String handleIllegalArgument(IllegalArgumentException e) {
    return "여기서 동작하지 않아요";
  }
}