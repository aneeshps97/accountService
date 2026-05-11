package com.example.AccountService.response;

import com.example.AccountService.constants.ErrorCodes;
import com.example.AccountService.dto.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class GenerateResponse {
    public  <T> ResponseEntity<Response<T>> formatResponse(ErrorCodes errorCode, T data){
        Response<T> response = new Response<>();
        response.setStatus(errorCode.getCode());
        response.setMessage(errorCode.getMessage());
        response.setData(data);
        return (new ResponseEntity<>(response,errorCode.getHttpStatus()));
    }
}
