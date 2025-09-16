package com.example.demo.Service;

import com.example.demo.Dto.UserDto;
import com.example.demo.Entity.UserEntity;
import com.example.demo.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository UserRepository;

    @Override
    public UserEntity createUser(UserDto userDto) {
        UserEntity userEntity = new UserEntity();
        userEntity.setUsername(userDto.getUsername());
        userEntity.setRole(userDto.getRole());
        return userEntity;
    }

    @Override
    public List<UserEntity> Get_All_Users(List<UserDto> userDtos) {
        UserEntity userEntity = new UserEntity();
        return List.of(userEntity);

    }

    @Override
    public void deleteUser(Long id) {
        UserRepository.deleteById(id);

    }

    @Override
    public UserEntity Updateuser(UserDto userDto) {
        UserEntity userEntity = new UserEntity();
        userEntity.setUsername(userDto.getUsername());
        userEntity.setRole(userDto.getRole());
        return userEntity;
    }
}
