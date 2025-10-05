package com.example.Bank_Account_Creation.calculator;

import com.example.Bank_Account_Creation.config.FDConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/*



 */
@Component
@RequiredArgsConstructor
public class FDCalculator {

    private final FDConfig fdConfig;

    public Double getInterestRate(int tenure) {
       return fdConfig.getInterestRate(tenure);
    }


}
