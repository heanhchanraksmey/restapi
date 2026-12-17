package kh.edu.istad.stockMS.mapper;


import kh.edu.istad.stockMS.dto.UserCreateRequest;
import kh.edu.istad.stockMS.dto.UserResponse;
import kh.edu.istad.stockMS.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "isActive", expression = "java(savedUser.getInactive() != null ? String.valueOf(!savedUser.getInactive()) : null)")
    UserResponse userToUserResponse(User savedUser);

    User mapUserCreateRequestToUser(UserCreateRequest userCreateRequest);
}
