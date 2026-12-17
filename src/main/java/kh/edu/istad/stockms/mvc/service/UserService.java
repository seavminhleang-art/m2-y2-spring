package kh.edu.istad.stockms.mvc.service;

import kh.edu.istad.stockms.mvc.domain.User;
import kh.edu.istad.stockms.mvc.dto.*;

import java.util.List;
import java.util.UUID;

public interface UserService {
    List<User> getAll();

    User getById(UUID id);

    void deletedById(UUID id);

    UserResponse createdUser(CreateUserRequest createUserRequest);

    UserResponse updatedUserById(UpdatedUserRequest updatedUserRequest, UUID id);
}
