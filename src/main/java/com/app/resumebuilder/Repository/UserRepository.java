package com.app.resumebuilder.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.app.resumebuilder.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);

}
