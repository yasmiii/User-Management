package com.springboot.usermanagement.service;

import com.springboot.usermanagement.dto.UserDto;
import com.springboot.usermanagement.model.User;
import com.springboot.usermanagement.repo.UserRepo;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserService {
    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ModelMapper modelMapper;

    public List<UserDto> getAllUsers() {
        List<User> userList = userRepo.findAll();
        return modelMapper.map(userList, new TypeToken<List<UserDto>>(){}.getType());
    }

    public UserDto createUser (UserDto userDto) {
        userRepo.save(modelMapper.map(userDto, User.class));
        return userDto;
    }

    public UserDto updateUser (UserDto userDto) {
        userRepo.save(modelMapper.map(userDto, User.class));
        return userDto;
    }

    public String deleteUser(Integer userId){
        userRepo.deleteById(userId);
        return "User deleted";
    }

    public UserDto getUserById(Integer userId) {
        User user = userRepo.getUserBy(userId);
        return modelMapper.map(user, UserDto.class);
    }
}
