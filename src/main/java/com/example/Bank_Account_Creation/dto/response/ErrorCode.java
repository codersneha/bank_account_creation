package com.example.Bank_Account_Creation.dto.response;


import lombok.Getter;

@Getter
public enum ErrorCode {
    ACCOUNT_NOT_FOUND_CODE(40400),
    GENERIC_ERROR_CODE(50000);

    int val;

    ErrorCode(int val) {
        this.val = val;
    }
}
