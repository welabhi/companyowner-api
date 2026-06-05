package com.companyowner.dtos;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@NoArgsConstructor
@Getter
@Setter
public class CompanyResponseDto {

    private Long companyId;

    private String cvr;

    private BigDecimal profitability;

    private String phoneNumber;

    private AddressDto address;

    private List<OwnerResponseDto> owners;

}
