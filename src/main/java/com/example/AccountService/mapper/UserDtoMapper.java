package com.example.AccountService.mapper;

import com.example.AccountService.dto.UserDto;
import com.example.AccountService.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserDtoMapper {
    public static User mapToUser(UserDto userDto,User user){
        user.setUserId(userDto.getUserId());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user.setName(userDto.getName());
        return user;
    }

    public static UserDto mapToUserDto(UserDto userDto,User user){
        userDto.setUserId(user.getUserId());
        userDto.setEmail(user.getEmail());
        userDto.setPassword(user.getPassword());
        userDto.setName(user.getName());
        return userDto;
    }
}
