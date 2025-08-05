package com.sasa.starcevic.blogexamples.postgresql.indexing.service;

import com.sasa.starcevic.blogexamples.postgresql.indexing.entity.UserFullyIndexed;
import com.sasa.starcevic.blogexamples.postgresql.indexing.entity.UserMinimalView;

import java.util.List;

public interface UserFullyIndexedService {
  List<UserFullyIndexed> findByEmailAndStatusAndRole(String email, String status, String role);
  List<UserFullyIndexed> findByEmailAndRole(String email, String role);
  List<UserFullyIndexed> findByStatusAndRole(String status, String role);

  List<UserMinimalView> findNative(String email, String status, String role);
}
