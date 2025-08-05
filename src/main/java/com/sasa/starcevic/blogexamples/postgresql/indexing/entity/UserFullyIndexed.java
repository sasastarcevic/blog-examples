package com.sasa.starcevic.blogexamples.postgresql.indexing.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "users_fully_indexed")
public class UserFullyIndexed {

  @Id
  @GeneratedValue
  private Long id;

  private String email;
  private String firstName;
  private String lastName;
  private String phone;
  private String country;
  private String city;
  private String zipCode;
  private LocalDate birthDate;
  private Boolean active;
  private String role;
  private String status;
  private LocalDateTime createdAt;
}
