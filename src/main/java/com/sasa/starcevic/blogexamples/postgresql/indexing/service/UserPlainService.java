package com.sasa.starcevic.blogexamples.postgresql.indexing.service;

import com.sasa.starcevic.blogexamples.postgresql.indexing.entity.UserMinimalView;
import com.sasa.starcevic.blogexamples.postgresql.indexing.entity.UserPlain;

import java.util.List;

public interface UserPlainService {
  List<UserPlain> findByEmailAndStatusAndRole(String email, String status, String role);
  List<UserPlain> findByEmailAndRole(String email, String role);
  List<UserPlain> findByStatusAndRole(String status, String role);

  List<UserMinimalView> findNative(String email, String status, String role);
}
