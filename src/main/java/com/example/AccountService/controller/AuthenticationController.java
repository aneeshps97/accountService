package com.example.AccountService.controller;

import com.example.AccountService.constants.ErrorCodes;
import com.example.AccountService.dto.UserDto;
import com.example.AccountService.entity.User;
import com.example.AccountService.exceptionhandler.AccountException;
import com.example.AccountService.mapper.UserDtoMapper;
import com.example.AccountService.response.GenerateResponse;
import com.example.AccountService.dto.Response;
import com.example.AccountService.service.IUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@Validated
@Tag(name = "Curd rest services for account")
public class AuthenticationController {
    static final Logger logger = LoggerFactory.getLogger(AuthenticationController.class);
    IUserService userService;
    GenerateResponse generateResponse;

    @Operation(summary = "create user",
    description = "For adding a new user to the system")
    @ApiResponse(responseCode = "100",description = "user created successfully")
    @PostMapping("/signUp")
    public ResponseEntity<Response<UserDto>> signUp(@Valid @RequestBody UserDto request) throws AccountException {
        logger.info("Request received for signUp ::{}", request);
        UserDto userDto = userService.add(UserDtoMapper.mapToUser(request, new User()));
        return generateResponse.formatResponse(ErrorCodes.USER_CREATED_SUCCESSFULLY, userDto);
    }

    @Operation(summary = "for loging in",
    description = "Api for allowing user to log in to the system")
    @ApiResponse(responseCode = "117",description = "login created")
    @CrossOrigin(origins = "*")
    @PostMapping("/logIn")
    public ResponseEntity<Response<UserDto>> logIn(@Valid @RequestBody UserDto request) throws AccountException {
        logger.info("Request received for login ::{}", request);
        UserDto userDto = userService.authenticateUser(UserDtoMapper.mapToUser(request, new User()));
        return generateResponse.formatResponse(ErrorCodes.USER_CREATED_SUCCESSFULLY, userDto);
    }

    @Operation(summary = "getting user deatils",
    description = "Getting user deatils based on their email id")
    @ApiResponse(responseCode = "114",description = "success")
    @GetMapping("/findUserByEmail")
    public ResponseEntity<Response<UserDto>> findUserByEmail(@Email @RequestParam String email) throws AccountException {
        logger.info("Request received for finding user by email ::{}", email);
        UserDto userDto = userService.findByEmail(email);
        return generateResponse.formatResponse(ErrorCodes.USER_FOUND, userDto);
    }

    @Operation(summary = "getting user details on id",
    description = "Getting user details based on the user id")
    @ApiResponse(responseCode = "114",description = "success")
    @GetMapping("/findUserById")
    public ResponseEntity<Response<UserDto>> findUserById(@Pattern(regexp = "^\\d{1,}$", message = "UserId must be a digit") @RequestParam int userId) throws AccountException {
        logger.info("Request received for finding user by UserId ::{}", userId);
        UserDto userDto = userService.findById(userId);
        return generateResponse.formatResponse(ErrorCodes.USER_FOUND, userDto);
    }

    @Operation(summary = "Deleting the user",
    description = "Deleting the user by id")
    @ApiResponse(responseCode = "115",description = "Deleted")
    @DeleteMapping("/deleteUserById")
    public ResponseEntity<Response<UserDto>> DeleteUserById(@Email(message = "Email not valid") @RequestParam String email) throws AccountException {
        logger.info("Request received for deleting user by email ::{}", email);
        userService.deleteUserByEmail(email);
        return generateResponse.formatResponse(ErrorCodes.USER_DELETED, null);
    }

    @Operation(summary = "updating  the user",
            description = "updating the user details by id")
    @ApiResponse(responseCode = "116",description = "user updated")
    @PutMapping("/updateUserDetails")
    public ResponseEntity<Response<UserDto>> updateUserDetails(@Valid @RequestBody UserDto request) throws AccountException {
        logger.info("Request received for updateUser ::{}", request);
         UserDto userDto = userService.updateUser(request);
        return generateResponse.formatResponse(ErrorCodes.USER_UPDATED_SUCCESSFULLY, userDto);
    }


    @GetMapping("/test")
    public boolean getValueTest() {
        return true;
    }
}

