package com.sasa.starcevic.blogexamples.postgresql.indexing.service;

import com.sasa.starcevic.blogexamples.postgresql.indexing.entity.UserIndexed;
import com.sasa.starcevic.blogexamples.postgresql.indexing.entity.UserMinimalView;
import com.sasa.starcevic.blogexamples.postgresql.indexing.repository.UserIndexedRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserIndexedServiceImpl implements UserIndexedService {

  private final UserIndexedRepository repository;

  public UserIndexedServiceImpl(UserIndexedRepository repository) {
    this.repository = repository;
  }

  @Override
  @Transactional(readOnly = true)
  public List<UserIndexed> findByEmailAndStatusAndRole(String email, String status, String role) {
    return repository.findAllByEmailAndStatusAndRole(email, status, role);
  }

  @Override
  @Transactional(readOnly = true)
  public List<UserMinimalView> findNative(String email, String status, String role) {
    return repository.nativeFindByEmailAndStatusAndRole(email, status, role);
  }

  @Override
  public List<UserIndexed> findByEmailAndRole(String email, String role) {
    return repository.findAllByEmailAndRole(email, role);
  }

  @Override
  public List<UserIndexed> findByStatusAndRole(String status, String role) {
    return repository.findAllByStatusAndRole(status, role);
  }

}
