package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.UserResponse;
import kh.edu.istad.restapi.model.User;
import org.hibernate.query.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {

    List<UserResponse> getAll();
    UserResponse getById(UUID id);




}
