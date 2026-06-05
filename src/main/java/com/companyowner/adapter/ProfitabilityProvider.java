package com.companyowner.adapter;

import java.math.BigDecimal;

public interface ProfitabilityProvider {
    BigDecimal getProfitability(String cvr);
}
