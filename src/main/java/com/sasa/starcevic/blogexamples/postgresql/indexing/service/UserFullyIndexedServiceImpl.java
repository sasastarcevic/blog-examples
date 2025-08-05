package com.sasa.starcevic.blogexamples.postgresql.indexing.service;

import com.sasa.starcevic.blogexamples.postgresql.indexing.entity.UserFullyIndexed;
import com.sasa.starcevic.blogexamples.postgresql.indexing.entity.UserMinimalView;
import com.sasa.starcevic.blogexamples.postgresql.indexing.repository.UserFullyIndexedRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserFullyIndexedServiceImpl implements UserFullyIndexedService {

  private final UserFullyIndexedRepository repository;

  public UserFullyIndexedServiceImpl(UserFullyIndexedRepository repository) {
    this.repository = repository;
  }

  @Override
  @Transactional(readOnly = true)
  public List<UserFullyIndexed> findByEmailAndStatusAndRole(String email, String status, String role) {
    return repository.findAllByEmailAndStatusAndRole(email, status, role);
  }

  @Override
  @Transactional(readOnly = true)
  public List<UserMinimalView> findNative(String email, String status, String role) {
    return repository.nativeFindByEmailAndStatusAndRole(email, status, role);
  }

  @Override
  public List<UserFullyIndexed> findByEmailAndRole(String email, String role) {
    return repository.findAllByEmailAndRole(email, role);
  }

  @Override
  public List<UserFullyIndexed> findByStatusAndRole(String status, String role) {
    return repository.findAllByStatusAndRole(status, role);
  }
}
