package com.example.Bank_Account_Creation.dto.response;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class MetaData {

    private final String requestId;
    private final Integer status;
    private final Integer errorCode;
    private final String errorMessage;
}