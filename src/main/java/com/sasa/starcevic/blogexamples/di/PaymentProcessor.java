package com.sasa.starcevic.blogexamples.di;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class PaymentProcessor {

  private final Map<String, PaymentService> services;

  public PaymentProcessor(Map<String, PaymentService> services) {
    this.services = services;
  }

  public void process(String method, double amount) {
    PaymentService service = services.get(method.toLowerCase());
    if (service != null) {
      service.pay(amount);
    } else {
      System.out.println("Unknown payment method: " + method);
    }
  }
}
