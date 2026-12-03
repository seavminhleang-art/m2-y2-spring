package kh.edu.istad.api_mvc.mvc.service.impl;

import kh.edu.istad.api_mvc.mvc.domain.User;
import kh.edu.istad.api_mvc.mvc.dto.CreateUserRequest;
import kh.edu.istad.api_mvc.mvc.dto.UpdatedUserRequest;
import kh.edu.istad.api_mvc.mvc.dto.UserResponse;
import kh.edu.istad.api_mvc.mvc.mapper.UserMapper;
import kh.edu.istad.api_mvc.mvc.repository.UserRepository;
import kh.edu.istad.api_mvc.mvc.repository.UserRepositoryInf;
import kh.edu.istad.api_mvc.mvc.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collections;
import java.util.List;
import java.util.UUID;
@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository ;
    private final UserRepositoryInf userRepositoryInf ;
    private final UserMapper userMapper;
    @Override
    public List<User> getAll() {
        User user = (User) userRepositoryInf.findAll().stream().map(userMapper::fromUserResponseToUser).toList();

        return Collections.singletonList(userRepositoryInf.save(user));
    }

    @Override
    public User getById(UUID id) {
        User user = userRepositoryInf.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"User Not found"));


        return userRepositoryInf.getReferenceById(id);
    }

    @Override
    public void deletedById(UUID id) {
        User deletedUser = userRepositoryInf.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"User Not found"));

       userRepositoryInf.delete(deletedUser);
    }

    @Override
    public UserResponse createdUser(CreateUserRequest createUserRequest) {
        User user = userMapper.mapUserRequestToUser(createUserRequest);
//        userRepositoryInf.findByName(createUserRequest.name()).orElseThrow(()-> new ResponseStatusException(HttpStatus.CONFLICT,"Name is already exist"));
        userRepositoryInf.findByName(createUserRequest.name()).ifPresent(User -> {
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Name is already exist") ;
        });
        user.setIsActive(Boolean.TRUE);
        User savedUser = userRepositoryInf.save(user);
        return userMapper.fromUserResponseToUser(savedUser);
    }

    @Override
    public UserResponse updatedUserById(UpdatedUserRequest updatedUserRequest, UUID id) {
        User updatedUserById= userRepositoryInf.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND,"User Not found"));
        updatedUserById.setIsActive(updatedUserRequest.isActive());
        updatedUserById.setName(updatedUserRequest.name());

       userMapper.mapUpdateRequestToUser(updatedUserRequest,updatedUserById);
        userRepositoryInf.save(updatedUserById) ;


        return userMapper.fromUserResponseToUser(updatedUserById);


    }


}
