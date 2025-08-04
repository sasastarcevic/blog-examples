package com.sasa.starcevic.blogexamples.springbeanscopes;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class HelloStudentController {

  @Autowired
  private Student student;

  @GetMapping("/singleton")
  public String singleton() {
    return "Singleton ID: " + student.getSingletonId();
  }

  @GetMapping("/prototype")
  public String prototype() {
    return "Prototype ID: " + student.getPrototypeId();
  }

  @GetMapping("/request")
  public String request() {
    return "Request ID: " + student.getRequestId();
  }

  @GetMapping("/session")
  public String session(HttpServletRequest req) {
    req.getSession(); // force session creation
    return "Session ID: " + student.getSessionId();
  }

  @PostMapping("/session/update")
  public String updateSessionName(@RequestParam String name) {
    student.getSessionBean().setName(name);
    return "Session name updated to: " + name;
  }

  @GetMapping("/session/name")
  public String getSessionName() {
    return "Session name: " + student.getSessionBean().getName();
  }
}
