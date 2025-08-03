package com.example.controlladvice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class TryCatchController {

  @GetMapping("/tryCatch")
  public String tryCatch() {
    try {
      throw new IllegalArgumentException("IllegalArgument 에러");
    } catch (Exception e) {
      return "에러가 발생했습니다. : " + e.getMessage();
    }
  }

  @GetMapping("/tryCatch2")
  public String tryCatch2() {
    try {
      throw new RuntimeException("Runtime 에러");
    } catch (Exception e) {
      return "에러가 발생했습니다. : " + e.getMessage();
    }
  }

}
