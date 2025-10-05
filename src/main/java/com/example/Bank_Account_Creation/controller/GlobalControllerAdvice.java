package com.example.Bank_Account_Creation.controller;

import com.example.Bank_Account_Creation.dto.response.AllErrorResponseWrapper;
import com.example.Bank_Account_Creation.dto.response.ErrorCode;
import com.example.Bank_Account_Creation.dto.response.MetaData;
import com.example.Bank_Account_Creation.dto.response.ResponseWrapperDto;
import com.example.Bank_Account_Creation.exception.AccountNotFoundException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Map;
import java.util.UUID;

@ControllerAdvice
public class GlobalControllerAdvice {
    Map<Class<? extends Exception>, ErrorCode> errorCodeMap = Map.of(AccountNotFoundException.class, ErrorCode.ACCOUNT_NOT_FOUND_CODE);


    @ExceptionHandler({AccountNotFoundException.class})
    public ResponseWrapperDto<Object> handleNotFoundException(Exception exception) {
        ResponseWrapperDto<Object> response = AllErrorResponseWrapper.builder()
                .data(null)
                .metaData(MetaData.builder()
                        .status(404)
                        .requestId(UUID.randomUUID().toString())
                        .errorMessage(exception.getMessage())
                        .errorCode(errorCodeMap.getOrDefault(exception.getClass(), ErrorCode.GENERIC_ERROR_CODE).getVal())
                        .build())
                .build();
        return response;
    }

    @ExceptionHandler({Exception.class})
    public ResponseWrapperDto<Object> handleException(Exception exception) {
        return AllErrorResponseWrapper.builder()
                .data(null)
                .metaData(MetaData.builder()
                        .status(500)
                        .requestId(UUID.randomUUID().toString())
                        .errorMessage(exception.getMessage())
                        .errorCode(errorCodeMap.getOrDefault(exception.getClass(), ErrorCode.GENERIC_ERROR_CODE).getVal())
                        .build())
                .build();
    }


}
