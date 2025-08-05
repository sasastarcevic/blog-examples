package com.sasa.starcevic.blogexamples.postgresql.indexing.service;

import com.sasa.starcevic.blogexamples.postgresql.indexing.entity.UserIndexed;
import com.sasa.starcevic.blogexamples.postgresql.indexing.entity.UserMinimalView;

import java.util.List;

public interface UserIndexedService {
  List<UserIndexed> findByEmailAndStatusAndRole(String email, String status, String role);
  List<UserIndexed> findByEmailAndRole(String email, String role);
  List<UserIndexed> findByStatusAndRole(String status, String role);

  List<UserMinimalView> findNative(String email, String status, String role);
}
