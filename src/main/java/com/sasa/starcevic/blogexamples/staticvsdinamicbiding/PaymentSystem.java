package com.sasa.starcevic.blogexamples.staticvsdinamicbiding;

class PaymentProcessor {
  static void logTransaction() {
    System.out.println("Logging transaction (general)");
  }

  void processPayment() {
    System.out.println("Processing generic payment");
  }
}

class CreditCardProcessor extends PaymentProcessor {
  static void logTransaction() {
    System.out.println("Logging credit card transaction");
  }

  @Override
  void processPayment() {
    System.out.println("Processing credit card payment");
  }
}

public class PaymentSystem {
  public static void main(String[] args) {
    PaymentProcessor payment = new CreditCardProcessor();

    // Static binding
    payment.logTransaction(); // Output: Logging transaction (general)

    // Dynamic binding
    payment.processPayment(); // Output: Processing credit card payment
  }
}
