package com.companyowner.dtos;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class OwnerResponseDto {

    private Long ownerId;

    private String name;

    private String cpr;

    private AddressDto address;
}
