package com.companyowner.services;

import com.companyowner.dtos.CompanyRequestDto;
import com.companyowner.dtos.CompanyResponseDto;

import java.util.List;


public interface CompanyService {

    CompanyResponseDto createCompany(CompanyRequestDto companyRequestDto);

    CompanyResponseDto updateCompany(CompanyRequestDto companyDto, Long companyId);

    CompanyResponseDto getCompanyById(Long companyId);

    List<CompanyResponseDto> getAllCompanies();

    void deleteCompany(Long companyId);

}
