package com.personasphere.server.repositories;

import com.personasphere.server.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository // Tells Spring that this is a Repository bean
public interface UserRepository extends JpaRepository<User, Long> {
    // Spring Data JPA will automatically create methods for us!
    // For example, we can later add:
    // Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email); 

    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}