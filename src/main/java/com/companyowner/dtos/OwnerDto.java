package com.companyowner.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class OwnerDto {

    @NotBlank
    private String name;

    @NotBlank
    private String cpr;

    @NotNull
    @Valid
    private AddressDto address;
}
