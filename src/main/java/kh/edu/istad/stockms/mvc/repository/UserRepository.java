package kh.edu.istad.stockms.mvc.repository;

import kh.edu.istad.stockms.mvc.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component

public interface UserRepository extends JpaRepository<User, UUID> {

    @Query (
            value = """
             SELECT EXISTS (
             SELECT u.id,u.name
             FROM User as u
             where u.name =?1
             
             
             )
""" ,
            nativeQuery = false

    )
    boolean checkName(String name) ;
    Optional<User> findByName(String name);

    Optional<User> findByNameAndIsActive(String name, Boolean isActive);

    boolean existsUserByName(String name);


}
