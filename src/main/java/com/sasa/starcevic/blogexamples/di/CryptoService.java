package com.sasa.starcevic.blogexamples.di;

import org.springframework.stereotype.Component;

@Component("crypto")
public class CryptoService implements PaymentService {
  public void pay(double amount) {
    System.out.println("Paid $" + amount + " using Bitcoin.");
  }

  public String getServiceName() {
    return "crypto";
  }
}