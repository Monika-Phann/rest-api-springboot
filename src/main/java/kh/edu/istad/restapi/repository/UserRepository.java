package kh.edu.istad.restapi.repository;

import kh.edu.istad.restapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {


    List<User> findByFullNameContainingIgnoreCase(String keyword);

    Optional<User> findByUsername(String username);

    boolean existsByUsername(String username);

    List<User> findByFullNameStartingWith(String prefix);

    List<User> findByUsernameOrFullName(String username, String fullName);

    Collection<Object> select();
}