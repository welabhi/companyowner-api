package com.companyowner.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

@NoArgsConstructor
@Getter
@Setter
public class CompanyRequestDto {

    @NotBlank(message = "CVR is required")
    @Size(min = 5, max = 15,message = "CVR must be 5 chars long")
    private String cvr;

    @NotBlank(message = "Phone number is required")
    @Size(min = 8, max = 15)
    private String phoneNumber;

    @NotNull(message = "Address is required")
    private AddressDto address;

    @NotEmpty(message = "At least one owner is required")
    @Valid
    private List<OwnerDto> owners;

}
