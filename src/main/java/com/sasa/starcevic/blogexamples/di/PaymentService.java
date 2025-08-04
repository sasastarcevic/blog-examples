package com.sasa.starcevic.blogexamples.di;

public interface PaymentService {
  void pay(double amount);
  String getServiceName();
}
