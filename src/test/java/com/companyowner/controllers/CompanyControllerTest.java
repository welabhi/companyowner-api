package com.companyowner.controllers;

import com.companyowner.dtos.CompanyRequestDto;
import com.companyowner.dtos.CompanyResponseDto;
import com.companyowner.services.CompanyService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CompanyControllerTest {
    @Mock
    private CompanyService companyService;

    private CompanyController companyController;

    @BeforeEach
    void setUp() {
        companyController = new CompanyController(companyService);
    }

    @Test
    void testCreateCompany() {

        CompanyRequestDto dto = new CompanyRequestDto();
        dto.setCvr("CVR12345");
        dto.setPhoneNumber("12345678");

        CompanyResponseDto response = new CompanyResponseDto();
        response.setCompanyId(1L);
        response.setCvr("CVR12345");

        when(companyService.createCompany(any())).thenReturn(response);

        ResponseEntity<CompanyResponseDto> result =
                companyController.createCompany(dto);

        assertThat(result.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(result.getBody()).isSameAs(response);
        verify(companyService).createCompany(dto);
    }


    @Test
    void testUpdateCompany() {
        CompanyRequestDto request = new CompanyRequestDto();
        request.setCvr("CVR12345");
        request.setPhoneNumber("12345678");

        CompanyResponseDto response = new CompanyResponseDto();
        response.setCompanyId(1L);
        response.setCvr("CVR12345");

        when(companyService.updateCompany(request, 1L)).thenReturn(response);

        ResponseEntity<CompanyResponseDto> result = companyController.updateCompany(request, 1L);

        assertThat(result.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(result.getBody()).isSameAs(response);
        verify(companyService).updateCompany(request, 1L);
    }

    @Test
    void testGetAllCompanies() {
        CompanyResponseDto response = new CompanyResponseDto();
        response.setCompanyId(1L);
        response.setCvr("CVR12345");
        CompanyResponseDto response1 = new CompanyResponseDto();
        response.setCompanyId(2L);
        response.setCvr("CVR12245");

        List<CompanyResponseDto> response2 = List.of(response, response1);

        when(companyService.getAllCompanies()).thenReturn(response2);

        ResponseEntity<List<CompanyResponseDto>> result = companyController.getAllCompanies();

        assertThat(result.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(result.getBody()).hasSize(2);
        verify(companyService).getAllCompanies();
    }

}
