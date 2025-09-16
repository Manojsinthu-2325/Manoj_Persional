package com.example.demo.Service;

import com.example.demo.Dto.UserDto;
import com.example.demo.Entity.UserEntity;

import java.util.List;

public interface UserService {
    UserEntity createUser(UserDto userDto);
    List<UserEntity> Get_All_Users(List<UserDto> userDtos);
    void deleteUser(Long id);
    UserEntity Updateuser(UserDto userDto);
}
