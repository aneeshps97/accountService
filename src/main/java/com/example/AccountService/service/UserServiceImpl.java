package com.example.AccountService.service;

import com.example.AccountService.constants.ErrorCodes;
import com.example.AccountService.dto.UserDto;
import com.example.AccountService.entity.User;
import com.example.AccountService.exceptionhandler.AccountException;
import com.example.AccountService.mapper.UserDtoMapper;
import com.example.AccountService.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImpl implements IUserService {
    UserRepository userRepository;

    @Override
    public UserDto add(User request) throws AccountException {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new AccountException(ErrorCodes.EMAIL_ALREADY_EXISTS);
        }
        User user = userRepository.save(request);
        return UserDtoMapper.mapToUserDto(new UserDto(), user);
    }

    @Override
    public UserDto updateUser(UserDto request) throws AccountException {
        User user = userRepository.findById(request.getUserId()).orElseThrow(() -> new AccountException(ErrorCodes.USER_NOT_FOUND));
        UserDtoMapper.mapToUser(request, user);
        user = userRepository.save(user);
        return UserDtoMapper.mapToUserDto(new UserDto(), user);
    }

    @Override
    public UserDto findByEmail(String email) throws AccountException {
        User user = (User) userRepository.findByEmail(email).orElseThrow(() -> new AccountException(ErrorCodes.USER_NOT_FOUND));
        return UserDtoMapper.mapToUserDto(new UserDto(), user);
    }

    @Override
    public UserDto authenticateUser(User request) throws AccountException {
        User user = (User) userRepository.findByEmail(request.getEmail().trim())
                .orElseThrow(() -> new AccountException(ErrorCodes.USER_NOT_FOUND));
        if (user.getPassword().equalsIgnoreCase(request.getPassword()))
            return UserDtoMapper.mapToUserDto(new UserDto(), user);
        else throw new AccountException(ErrorCodes.WRONG_PASSWORD);
    }

    @Override
    public UserDto findById(int userId) throws AccountException {
        User user = (User) userRepository.findById(userId).orElseThrow(() -> new AccountException(ErrorCodes.USER_NOT_FOUND));
        return UserDtoMapper.mapToUserDto(new UserDto(), user);
    }

    @Override
    public void deleteUserByEmail(String email) throws AccountException {
        User user = (User) userRepository.findByEmail(email).orElseThrow(() -> new AccountException(ErrorCodes.USER_NOT_FOUND));
        userRepository.deleteById(user.getUserId());
    }
}
