package com.example.serviceA.service;

import com.example.serviceA.dto.UserRequest;
import com.example.serviceA.dto.UserResponse;
import com.example.serviceA.entity.UserEntity;
import com.example.serviceA.repository.UserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public List<UserResponse> getAllUser() {
        List<UserResponse> userResponses = new ArrayList<>();
        List<UserEntity> userEntities = userRepository.findAll();
        for (UserEntity entity : userEntities){
            UserResponse response = new UserResponse();
            BeanUtils.copyProperties(entity,response);
            userResponses.add(response);
        }
        return userResponses;
    }

    public Page<UserResponse> getAllUser(Pageable pageable) {
        List<UserResponse> userResponses = new ArrayList<>();
        Page<UserEntity> userEntities = userRepository.findAll(pageable);
        for (UserEntity entity : userEntities.getContent()) {
            UserResponse response = new UserResponse();
            BeanUtils.copyProperties(entity,response);
            userResponses.add(response);
        }
        return new PageImpl<>(
                userResponses,
                pageable,
                userEntities.getTotalElements()
        );
    }

    public UserResponse saveUser(UserRequest userRequest) {
        return  null;
    }

    public void deleteUser(String id) {
    }

    public List<UserResponse> getAllUserById(String id) {
        return null;
    }

    public UserResponse updateUser(String id, UserRequest request) {
        return null;
    }

    public UserResponse patchUser(Long id, Map<String, Object> updates) {
        return null;
    }
}
