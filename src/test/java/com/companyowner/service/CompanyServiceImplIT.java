package com.companyowner.service;

import com.companyowner.adapter.ProfitabilityProvider;
import com.companyowner.dtos.AddressDto;
import com.companyowner.dtos.CompanyRequestDto;
import com.companyowner.dtos.CompanyResponseDto;
import com.companyowner.dtos.OwnerDto;
import com.companyowner.exceptions.ResourceNotFoundException;
import com.companyowner.repositories.CompanyRepo;
import com.companyowner.services.CompanyService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@ActiveProfiles("test")
public class CompanyServiceImplIT {

    @Autowired
    private CompanyService companyService;

    @Autowired
    private CompanyRepo companyRepo;

    @BeforeEach
    void cleanDatabase() {
        companyRepo.deleteAll();
    }

    private CompanyRequestDto createCompanyRequestDto() {
        AddressDto companyAddress = new AddressDto();
        companyAddress.setCity("Copenhagen");
        companyAddress.setPostalCode("2300");
        companyAddress.setCountry("Denmark");

        AddressDto ownerAddress = new AddressDto();
        ownerAddress.setCity("Odense");
        ownerAddress.setPostalCode("5000");
        ownerAddress.setCountry("Denmark");

        OwnerDto ownerDto = new OwnerDto();
        ownerDto.setName("John Doe");
        ownerDto.setCpr("123456-7890");
        ownerDto.setAddress(ownerAddress);

        CompanyRequestDto request = new CompanyRequestDto();
        request.setCvr("12345678");
        request.setPhoneNumber("99999999");
        request.setAddress(companyAddress);
        request.setOwners(List.of(ownerDto));

        return request;
    }

    @TestConfiguration
    static class TestConfig {

        @Bean
        public ProfitabilityProvider profitabilityProvider() {
            return cvr -> BigDecimal.valueOf(5000);
        }
    }

    @Test
    void testCreateCompany() {
        CompanyRequestDto request = createCompanyRequestDto();

        CompanyResponseDto response = companyService.createCompany(request);

        assertThat(response).isNotNull();
        assertThat(response.getCompanyId()).isNotNull();
        assertThat(response.getCvr()).isEqualTo("12345678");
        assertThat(response.getPhoneNumber()).isEqualTo("99999999");
        assertThat(response.getProfitability())
                .isEqualByComparingTo(BigDecimal.valueOf(5000));

        assertThat(response.getAddress()).isNotNull();
        assertThat(response.getAddress().getCity()).isEqualTo("Copenhagen");

        assertThat(response.getOwners()).isNotNull();
        assertThat(response.getOwners()).hasSize(1);
        assertThat(response.getOwners().get(0).getName()).isEqualTo("John Doe");
    }

    @Test
    void testUpdateCompanyShouldThrowException() {
        CompanyRequestDto request = createCompanyRequestDto();

        assertThrows(ResourceNotFoundException.class, () -> {
            companyService.updateCompany(request, 999L);
        });
    }

}
