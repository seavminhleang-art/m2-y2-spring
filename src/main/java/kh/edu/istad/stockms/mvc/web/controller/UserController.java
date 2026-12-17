package kh.edu.istad.stockms.mvc.web.controller;


import jakarta.validation.Valid;
import kh.edu.istad.stockms.mvc.domain.User;
import kh.edu.istad.stockms.mvc.dto.CreateUserRequest;
import kh.edu.istad.stockms.mvc.dto.UpdatedUserRequest;
import kh.edu.istad.stockms.mvc.dto.UserResponse;
import kh.edu.istad.stockms.mvc.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@RestControllerAdvice
public class UserController {
    //
    private final UserService userService;

    @GetMapping
    public List<User> getAllUser() {
        return userService.getAll();
    }

    @GetMapping("{id}")
    public User getUserById(UUID id) {
        return userService.getById(id);
    }
    @DeleteMapping("{id}")
    public void deleteById( @PathVariable  UUID id) {
        userService.deletedById(id);
    }

    @PostMapping
    public UserResponse createNew(@Valid @RequestBody CreateUserRequest createUserRequest) {
        return userService.createdUser(createUserRequest) ;
    }
    @PatchMapping("{code}")
    public UserResponse updatedUser (@RequestBody UpdatedUserRequest request,UUID code) {
        return userService.updatedUserById(request,code) ;
    }

}