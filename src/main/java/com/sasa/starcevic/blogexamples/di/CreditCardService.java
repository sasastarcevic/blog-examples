package com.sasa.starcevic.blogexamples.di;

import org.springframework.stereotype.Component;

@Component("credit")
public class CreditCardService implements PaymentService {
  public void pay(double amount) {
    System.out.println("Paid $" + amount + " using Credit Card.");
  }

  public String getServiceName() {
    return "credit";
  }
}
