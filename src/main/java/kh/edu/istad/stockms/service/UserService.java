package kh.edu.istad.stockms.service;

import kh.edu.istad.stockms.dto.UserCreateRequest;
import kh.edu.istad.stockms.dto.UserResponse;
import kh.edu.istad.stockms.dto.UserUpdateRequest;
import kh.edu.istad.stockms.model.User;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public interface UserService {

    // Update user by ID
    UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest);

    UserResponse create(UserCreateRequest userCreateRequest);

    Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize);

    //Your Login
    List<UserResponse> getAll();
    UserResponse getById(UUID id);
    UserResponse create(User user);
    void deleteById(UUID id);
}