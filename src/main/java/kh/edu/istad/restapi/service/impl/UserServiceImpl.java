package kh.edu.istad.restapi.service.impl;

import kh.edu.istad.restapi.dto.UserResponse;
import kh.edu.istad.restapi.mapper.UserMapper;
import kh.edu.istad.restapi.model.User;
import kh.edu.istad.restapi.repository.UserRepository;
import kh.edu.istad.restapi.service.UserService;
import lombok.RequiredArgsConstructor;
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
    public List<UserResponse> getAll(){
        return userRepository.selectAll()
                .stream()
                .map(userMapper::mapUserToUserResponse)
                .toList();
    }
    @Override
    public UserResponse getById(UUID id){
        return userRepository.selectById(id)
                .map(userMapper::mapUserToUserResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));
    }

//    @Override
//    public UserResponse createUser(User user) {
//        return null;
//    }
//
//    @Override
//    public UserResponse deleteById(UUID id) {
//        return null;
//    }

//    @Override
//    public User createUser(User user) {
//        return null;
//    }

//    @Override
//    public UserResponse createUser(User user) {
//
//        return userRepository.save(user);
//    }
//
//    @Override
//    public UserResponse deleteById(UUID id) {
//       return userRepository.deleteById(id);

    }


