package com.sasa.starcevic.blogexamples.postgresql.indexing.repository;

import com.sasa.starcevic.blogexamples.postgresql.indexing.entity.UserIndexed;
import com.sasa.starcevic.blogexamples.postgresql.indexing.entity.UserMinimalView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserIndexedRepository extends JpaRepository<UserIndexed, Long>,
    JpaSpecificationExecutor<UserIndexed> {

  List<UserIndexed> findAllByEmailAndStatusAndRole(String email, String status, String role);
  List<UserIndexed> findAllByEmailAndRole(String email, String role);
  List<UserIndexed> findAllByStatusAndRole(String status, String role);

  @Query(value = """
        SELECT * FROM users_indexed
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
