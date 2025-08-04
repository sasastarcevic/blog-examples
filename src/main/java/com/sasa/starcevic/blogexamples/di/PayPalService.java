package com.sasa.starcevic.blogexamples.di;

import org.springframework.stereotype.Component;

@Component("paypal")
public class PayPalService implements PaymentService {
  public void pay(double amount) {
    System.out.println("Paid $" + amount + " using PayPal.");
  }

  public String getServiceName() {
    return "paypal";
  }
}
