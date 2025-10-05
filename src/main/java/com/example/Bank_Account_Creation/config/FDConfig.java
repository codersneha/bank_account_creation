package com.example.Bank_Account_Creation.config;


import lombok.Data;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Data
@Configuration
public class FDConfig {

    private Map<Integer, Double> interestRates;

    //6-> 4.0
    //12 -> 5.0
    //24-> 6.0
    //30 -> 7.0
    //120 -> 8.0


    public Double getInterestRate(int tenure) {
        for(Integer key: interestRates.keySet()) {
            if(tenure<=key) {
                return interestRates.get(key);
            }
        }
        return 0.0;
    }



}
