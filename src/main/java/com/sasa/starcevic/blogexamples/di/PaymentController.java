package com.sasa.starcevic.blogexamples.di;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

  private final PaymentProcessor processor;

  public PaymentController(PaymentProcessor processor) {
    this.processor = processor;
  }

  @PostMapping
  public String makePayment(@RequestParam double amount, @RequestParam String method) {
    processor.process(method, amount);
    return "Payment of $" + amount + " processed using: " + method;
  }
}