package com.example.AccountService.constants;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
@Getter
public enum ErrorCodes {
    VALIDATION_FAILED(98,"ValidationFailed",HttpStatus.BAD_REQUEST),
    GENERAL_EXCEPTION(99, "Error", HttpStatus.CONFLICT),
    USER_CREATED_SUCCESSFULLY(100, "UserCreated", HttpStatus.OK),
    EMAIL_ALREADY_EXISTS(102,"emailAlreadyExists" , HttpStatus.BAD_REQUEST),
    USER_NOT_FOUND(103,"user not found",HttpStatus.BAD_REQUEST),
    WRONG_PASSWORD(104,"Wrong password",HttpStatus.BAD_REQUEST),
    USER_FOUND(114, "Success", HttpStatus.OK),
    USER_DELETED(115,"Deleted",HttpStatus.OK),
    USER_UPDATED_SUCCESSFULLY(116,"Updated",HttpStatus.OK),
    USER_LOGIN_SUCCESS(117,"Login success",HttpStatus.OK);


    private final int code;
    private final String message;
    private final HttpStatus httpStatus;

    ErrorCodes(int code, String message, HttpStatus httpStatus) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
    }
}