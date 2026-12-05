package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.UserCreateRequest;
import kh.edu.istad.restapi.dto.UserResponse;
import kh.edu.istad.restapi.dto.UserUpdateRequest;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {

    List<UserResponse> getAll();
    Page<UserResponse> getAllUserWithPagination(int pageNumber, int pageSize);
    UserResponse getById(UUID id);
    UserResponse create(UserCreateRequest userCreateRequest);
    UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest);
    Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize);
}
