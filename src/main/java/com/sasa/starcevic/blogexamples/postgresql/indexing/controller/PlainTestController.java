package com.sasa.starcevic.blogexamples.postgresql.indexing;

import com.sasa.starcevic.blogexamples.postgresql.indexing.entity.UserMinimalView;
import com.sasa.starcevic.blogexamples.postgresql.indexing.entity.UserPlain;
import com.sasa.starcevic.blogexamples.postgresql.indexing.service.UserPlainService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/test/plain")
public class PlainTestController {

  private final UserPlainService service;

  public PlainTestController(UserPlainService service) {
    this.service = service;
  }

  @GetMapping("/three-fields")
  public Map<String, Object> testThreeFields(
      @RequestParam String email,
      @RequestParam String status,
      @RequestParam String role) {

    long start = System.nanoTime();
    List<UserPlain> results = service.findByEmailAndStatusAndRole(email, status, role);
    long end = System.nanoTime();

    return Map.of(
        "query", "email + status + role",
        "duration_ms", (end - start) / 1_000_000.0,
        "result_count", results.size()
    );
  }

  @GetMapping("/native/three-fields")
  public Map<String, Object> testNativeThreeFields(
      @RequestParam String email,
      @RequestParam String status,
      @RequestParam String role) {

    long start = System.nanoTime();
    List<UserMinimalView> result = service.findNative(email, status, role);
    long end = System.nanoTime();

    return Map.of(
        "type", "native",
        "query", "email + status + role",
        "duration_ms", (end - start) / 1_000_000.0,
        "count", result.size()
    );
  }

  @GetMapping("/email-role")
  public Map<String, Object> testEmailRole(
      @RequestParam String email,
      @RequestParam String role) {

    long start = System.nanoTime();
    List<UserPlain> results = service.findByEmailAndRole(email, role);
    long end = System.nanoTime();

    return Map.of(
        "query", "email + role",
        "duration_ms", (end - start) / 1_000_000.0,
        "result_count", results.size()
    );
  }

  @GetMapping("/status-role")
  public Map<String, Object> testStatusRole(
      @RequestParam String status,
      @RequestParam String role) {

    long start = System.nanoTime();
    List<UserPlain> results = service.findByStatusAndRole(status, role);
    long end = System.nanoTime();

    return Map.of(
        "query", "status + role",
        "duration_ms", (end - start) / 1_000_000.0,
        "result_count", results.size()
    );
  }
}
