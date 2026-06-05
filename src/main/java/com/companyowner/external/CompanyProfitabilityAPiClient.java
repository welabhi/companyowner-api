package com.companyowner.external;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class CompanyProfitabilityAPiClient {

    //mocked
    public BigDecimal getCompanyProfit(String cvr){
        BigDecimal profitability = BigDecimal.valueOf(Math.random() * 1000000)
                .setScale(2, RoundingMode.HALF_UP);
        return profitability;
    }
}
