package com.sasa.starcevic.blogexamples.postgresql.indexing.repository;

import com.sasa.starcevic.blogexamples.postgresql.indexing.entity.UserFullyIndexed;
import com.sasa.starcevic.blogexamples.postgresql.indexing.entity.UserIndexed;
import com.sasa.starcevic.blogexamples.postgresql.indexing.entity.UserMinimalView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserFullyIndexedRepository extends JpaRepository<UserFullyIndexed, Long>,
    JpaSpecificationExecutor<UserIndexed> {

  List<UserFullyIndexed> findAllByEmail(String email);
  List<UserFullyIndexed> findAllByStatus(String status);
  List<UserFullyIndexed> findAllByRole(String role);
  List<UserFullyIndexed> findAllByEmailAndStatus(String email, String status);
  List<UserFullyIndexed> findAllByEmailAndRole(String email, String role);
  List<UserFullyIndexed> findAllByStatusAndRole(String status, String role);
  List<UserFullyIndexed> findAllByEmailAndStatusAndRole(String email, String status, String role);

  @Query(value = """
        SELECT * FROM users_fully_indexed
        WHERE email = :email
          AND status = :status
          AND role = :role
        """, nativeQuery = true)
  List<UserMinimalView> nativeFindByEmailAndStatusAndRole(
      @Param("email") String email,
      @Param("status") String status,
      @Param("role") String role
  );
}
