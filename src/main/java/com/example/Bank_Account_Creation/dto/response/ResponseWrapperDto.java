package com.example.Bank_Account_Creation.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class ResponseWrapperDto<T> {

    private final T data;
    private final MetaData metaData;

}