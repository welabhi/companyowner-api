package com.companyowner.adapter.impl;

import com.companyowner.adapter.ProfitabilityProvider;
import com.companyowner.external.CompanyProfitabilityAPiClient;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class CompanyApiAdapterImpl implements ProfitabilityProvider {

    private final CompanyProfitabilityAPiClient companyProfitabilityAPiClient;

    public CompanyApiAdapterImpl(CompanyProfitabilityAPiClient companyProfitabilityAPiClient) {
        this.companyProfitabilityAPiClient = companyProfitabilityAPiClient;
    }

    @Override
    public BigDecimal getProfitability(String cvr) {

        return companyProfitabilityAPiClient.getCompanyProfit(cvr);
    }
}
