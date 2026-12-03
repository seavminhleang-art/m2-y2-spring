package kh.edu.istad.api_mvc.mvc.service.impl;

import kh.edu.istad.api_mvc.mvc.domain.User;
import kh.edu.istad.api_mvc.mvc.dto.CreateUserRequest;
import kh.edu.istad.api_mvc.mvc.dto.UserResponse;
import kh.edu.istad.api_mvc.mvc.mapper.UserMapper;
import kh.edu.istad.api_mvc.mvc.repository.UserRepository;
import kh.edu.istad.api_mvc.mvc.repository.UserRepositoryInf;
import kh.edu.istad.api_mvc.mvc.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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
        return userRepository.selectById(id).orElse(null);
    }

    @Override
    public User deletedById(UUID id) {
         userRepository.deletedById(id);
        return  null ;
    }

    @Override
    public UserResponse createdUser(CreateUserRequest createUserRequest) {
        User user = userMapper.mapUserRequestToUser(createUserRequest);
        user.setIsActive(Boolean.TRUE);
        User savedUser = userRepositoryInf.save(user);
        return userMapper.fromUserResponseToUser(savedUser);
    }




}
