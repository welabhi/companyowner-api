package com.companyowner.services.impl;

import com.companyowner.adapter.ProfitabilityProvider;
import com.companyowner.dtos.CompanyRequestDto;
import com.companyowner.dtos.CompanyResponseDto;
import com.companyowner.entities.Address;
import com.companyowner.entities.Company;
import com.companyowner.entities.Owner;
import com.companyowner.exceptions.ResourceNotFoundException;
import com.companyowner.repositories.CompanyRepo;
import com.companyowner.services.CompanyService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepo companyRepo;

    private final ProfitabilityProvider profitabilityProvider;

    private final ModelMapper modelMapper;

    public CompanyServiceImpl(CompanyRepo companyRepo, ProfitabilityProvider profitabilityProvider, ModelMapper modelMapper) {
        this.companyRepo = companyRepo;
        this.profitabilityProvider = profitabilityProvider;
        this.modelMapper = modelMapper;
    }


    @Override
    public CompanyResponseDto createCompany(CompanyRequestDto companyRequestDto) {
        Company cmp = toCompanyEntity(companyRequestDto);
        cmp.setProfitability(profitabilityProvider.getProfitability(companyRequestDto.getCvr()));
        cmp.getOwners()
                .forEach(owner -> owner.setCompany(cmp));
        Company saved = companyRepo.save(cmp);
        return toResponseDto(saved);
    }

    @Override
    public CompanyResponseDto updateCompany(CompanyRequestDto companyDto, Long companyId) {

        Company existingCompany = companyRepo.findById(companyId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Company", "Id", companyId));

        existingCompany.setCvr(companyDto.getCvr());
        existingCompany.setPhoneNumber(companyDto.getPhoneNumber());

        // Update profitability
        existingCompany.setProfitability(
                profitabilityProvider.getProfitability(companyDto.getCvr())
        );

        // Update embedded address
        Address address = new Address();
        address.setCity(companyDto.getAddress().getCity());
        address.setPostalCode(companyDto.getAddress().getPostalCode());
        address.setCountry(companyDto.getAddress().getCountry());
        existingCompany.setAddress(address);

        // Handle owners because orphanRemoval = true
        existingCompany.getOwners().clear();

        Set<Owner> updatedOwners = companyDto.getOwners()
                .stream()
                .map(ownerDto -> {
                    Owner owner = new Owner();
                    owner.setName(ownerDto.getName());
                    owner.setCpr(ownerDto.getCpr());

                    Address ownerAddress = new Address();
                    ownerAddress.setCity(ownerDto.getAddress().getCity());
                    ownerAddress.setPostalCode(ownerDto.getAddress().getPostalCode());
                    ownerAddress.setCountry(ownerDto.getAddress().getCountry());

                    owner.setAddress(ownerAddress);

                    // maintaining bidirectional mapping
                    owner.setCompany(existingCompany);

                    return owner;
                })
                .collect(Collectors.toSet());

        existingCompany.getOwners().addAll(updatedOwners);

        // Save updated entity
        Company savedCompany = companyRepo.save(existingCompany);

        return toResponseDto(savedCompany);
    }

    @Override
    public CompanyResponseDto getCompanyById(Long companyId) {
        Company existingCompany = companyRepo.findById(companyId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Company", "Id", companyId));

        return toResponseDto(existingCompany);
    }

    @Override
    public List<CompanyResponseDto> getAllCompanies() {
        List<Company> companyList = companyRepo.findAll();

        return companyList.stream().map(cl -> toResponseDto(cl)).toList();
    }

    @Override
    public void deleteCompany(Long companyId) {

        Company existingCompany = companyRepo.findById(companyId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Company", "Id", companyId));
        companyRepo.delete(existingCompany);
    }


    private CompanyResponseDto toResponseDto(Company company) {

        return modelMapper.map(company, CompanyResponseDto.class);
    }


    private Company toCompanyEntity(CompanyRequestDto companyRequestDto) {
        return modelMapper.map(companyRequestDto, Company.class);
    }
}
