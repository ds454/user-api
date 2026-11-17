package ds454.locomotive.userapi.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ds454.locomotive.userapi.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByUsername(String username);
    List<User> findByUsernameLike(String username);
    boolean existsByUsername(String username);
    Optional<User> findByUsernameContainingIgnoreCase(String query, PageRequest of);
}
