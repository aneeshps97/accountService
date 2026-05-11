package com.example.AccountService.exceptionhandler;

import com.example.AccountService.constants.ErrorCodes;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Component
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AccountException extends RuntimeException  {
    ErrorCodes errorCode;
}
