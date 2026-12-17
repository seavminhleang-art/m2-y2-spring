package kh.edu.istad.stockms.mvc.mapper;

import kh.edu.istad.stockms.mvc.domain.User;
import kh.edu.istad.stockms.mvc.dto.CreateUserRequest;
import kh.edu.istad.stockms.mvc.dto.UpdatedUserRequest;
import kh.edu.istad.stockms.mvc.dto.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse fromUserResponseToUser(User user) ;
    User mapUserRequestToUser(CreateUserRequest createUserRequest);
    void mapUpdateRequestToUser(UpdatedUserRequest updatedUserRequest,  @MappingTarget User user);

}
