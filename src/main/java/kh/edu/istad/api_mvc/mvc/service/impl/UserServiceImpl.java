package kh.edu.istad.api_mvc.mvc.service.impl;

import kh.edu.istad.api_mvc.mvc.domain.Category;
import kh.edu.istad.api_mvc.mvc.domain.User;
import kh.edu.istad.api_mvc.mvc.dto.*;
import kh.edu.istad.api_mvc.mvc.mapper.CategoryMapper;
import kh.edu.istad.api_mvc.mvc.mapper.UserMapper;
import kh.edu.istad.api_mvc.mvc.repository.CategoryRepository;
import kh.edu.istad.api_mvc.mvc.repository.ProductsRepository;
import kh.edu.istad.api_mvc.mvc.repository.UserRepository;
import kh.edu.istad.api_mvc.mvc.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collections;
import java.util.List;
import java.util.UUID;
@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {
    private final ProductsRepository productsRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final UserMapper userMapper;
    private final CategoryMapper mapper;

    @Override
    public List<User> getAll() {

        User user = (User) userRepository.findAll().stream().map(userMapper::fromUserResponseToUser).toList();

        return Collections.singletonList(userRepository.save(user));
    }

    @Override
    public User getById(UUID id) {
        User user = userRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User Not found"));


        return userRepository.getReferenceById(id);
    }

    @Override
    public void deletedById(UUID id) {
        User deletedUser = userRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User Not found"));

        userRepository.delete(deletedUser);
    }

    @Override
    public UserResponse createdUser(CreateUserRequest createUserRequest) {
        User user = userMapper.mapUserRequestToUser(createUserRequest);
//        userRepositoryInf.findByName(createUserRequest.name()).orElseThrow(()-> new ResponseStatusException(HttpStatus.CONFLICT,"Name is already exist"));
        userRepository.findByName(createUserRequest.name()).ifPresent(User -> {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Name is already exist");
        });
        if (userRepository.existsUserByName(createUserRequest.name())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Name is already exist");

        }

        user.setIsActive(Boolean.TRUE);
        User savedUser = userRepository.save(user);
        return userMapper.fromUserResponseToUser(savedUser);
    }

    @Override
    public UserResponse updatedUserById(UpdatedUserRequest updatedUserRequest, UUID id) {
        User updatedUserById = userRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User Not found"));
        updatedUserById.setIsActive(updatedUserRequest.isActive());
        updatedUserById.setName(updatedUserRequest.name());

        userMapper.mapUpdateRequestToUser(updatedUserRequest, updatedUserById);
        userRepository.save(updatedUserById);


        return userMapper.fromUserResponseToUser(updatedUserById);


    }




}
