package kh.edu.istad.api_mvc.mvc.mapper;

import kh.edu.istad.api_mvc.mvc.domain.User;
import kh.edu.istad.api_mvc.mvc.dto.CreateUserRequest;
import kh.edu.istad.api_mvc.mvc.dto.UpdatedUserRequest;
import kh.edu.istad.api_mvc.mvc.dto.UserResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse fromUserResponseToUser(User user) ;
    User mapUserRequestToUser(CreateUserRequest createUserRequest);
    void mapUpdateRequestToUser(UpdatedUserRequest updatedUserRequest,User user);
}
