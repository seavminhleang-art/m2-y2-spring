package kh.edu.istad.api_mvc.mvc.repository;

import kh.edu.istad.api_mvc.mvc.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepositoryInf extends JpaRepository<User, UUID> {
    Optional<User> findByName(String name);

    Optional<User> findByNameAndIsActive(String name, Boolean isActive);



}
