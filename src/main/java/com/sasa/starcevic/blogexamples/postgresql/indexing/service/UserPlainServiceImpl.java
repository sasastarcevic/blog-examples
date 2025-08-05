package com.sasa.starcevic.blogexamples.postgresql.indexing.service;

import com.sasa.starcevic.blogexamples.postgresql.indexing.entity.UserMinimalView;
import com.sasa.starcevic.blogexamples.postgresql.indexing.entity.UserPlain;
import com.sasa.starcevic.blogexamples.postgresql.indexing.repository.UserPlainRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserPlainServiceImpl implements UserPlainService {

  private final UserPlainRepository repository;

  public UserPlainServiceImpl(UserPlainRepository repository) {
    this.repository = repository;
  }

  @Override
  @Transactional(readOnly = true)
  public List<UserPlain> findByEmailAndStatusAndRole(String email, String status, String role) {
    return repository.findAllByEmailAndStatusAndRole(email, status, role);
  }

  @Override
  @Transactional(readOnly = true)
  public List<UserMinimalView> findNative(String email, String status, String role) {
    return repository.nativeFindByEmailAndStatusAndRole(email, status, role);
  }

  @Override
  public List<UserPlain> findByEmailAndRole(String email, String role) {
    return repository.findAllByEmailAndRole(email, role);
  }

  @Override
  public List<UserPlain> findByStatusAndRole(String status, String role) {
    return repository.findAllByStatusAndRole(status, role);
  }

}
