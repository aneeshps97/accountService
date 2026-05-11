package com.example.AccountService.service;

import com.example.AccountService.dto.UserDto;
import com.example.AccountService.entity.User;
import com.example.AccountService.exceptionhandler.AccountException;
import org.springframework.stereotype.Service;

@Service
public interface IUserService {
    public UserDto add(User request) throws AccountException;
    public UserDto updateUser(UserDto request) throws AccountException;
    public UserDto findByEmail(String email) throws AccountException;
    public UserDto authenticateUser(User request) throws AccountException;
    public UserDto findById(int userId) throws AccountException;
    public void deleteUserByEmail(String email) throws AccountException;
}

