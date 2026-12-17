package kh.edu.istad.stockMS.service.impl;

import kh.edu.istad.stockMS.dto.UserCreateRequest;
import kh.edu.istad.stockMS.dto.UserResponse;
import kh.edu.istad.stockMS.dto.UserUpdateRequest;
import kh.edu.istad.stockMS.mapper.UserMapper;
import kh.edu.istad.stockMS.model.User;
import kh.edu.istad.stockMS.repository.UserRepository;
import kh.edu.istad.stockMS.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::userToUserResponse)
                .toList();
    }

    @Override
    public Page<UserResponse> getAllUserWithPagination(int pageNumber, int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        return userRepository.findAll(pageable)
                .map(userMapper::userToUserResponse);
    }

    @Override
    public UserResponse getById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::userToUserResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found with id: " + id
                ));
    }


    @Override
    public UserResponse create(UserCreateRequest userCreateRequest) {
        if (userCreateRequest == null
                || userCreateRequest.name() == null || userCreateRequest.name().isBlank()
                || userCreateRequest.username() == null || userCreateRequest.username().isBlank()
                || userCreateRequest.password() == null || userCreateRequest.password().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "name, username, and password are required");
        }

        // validate username
        if (userRepository.existsByUsername(userCreateRequest.username())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Username already exists");
        }

        // transfer or map dto to entity
        User user = userMapper.mapUserCreateRequestToUser(userCreateRequest);
        user.setIsActive(true);

        // save into database
        User savedUser = userRepository.save(user);

        // response as DTO
        return userMapper.userToUserResponse(savedUser);
    }

    @Override
    public UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest) {
        User updateUser = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return null;
    }

    @Override
    public Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize) {
        return getAllUserWithPagination(pageNumber, pageSize);
    }
}
