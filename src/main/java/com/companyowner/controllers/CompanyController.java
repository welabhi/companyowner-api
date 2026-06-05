package com.companyowner.controllers;

import com.companyowner.dtos.CompanyRequestDto;
import com.companyowner.dtos.CompanyResponseDto;
import com.companyowner.exceptions.ApiResponse;
import com.companyowner.services.CompanyService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/companies")
public class CompanyController {

    private final CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @PostMapping("/")
    public ResponseEntity<CompanyResponseDto> createCompany(@Valid @RequestBody CompanyRequestDto companyRequestDto){

        CompanyResponseDto createdCompany = companyService.createCompany(companyRequestDto);

        return new ResponseEntity<>(createdCompany, HttpStatus.CREATED);
    }

    @PutMapping("/{companyId}")
    public ResponseEntity<CompanyResponseDto> updateCompany(@Valid @RequestBody CompanyRequestDto dto,
                                              @PathVariable Long companyId){
        CompanyResponseDto updatedCompany = companyService.updateCompany(dto, companyId);

        return ResponseEntity.ok(updatedCompany);
    }


    @GetMapping("/{companyId}")
    public ResponseEntity<CompanyResponseDto> getSingleCompany(@PathVariable Long companyId) {
        CompanyResponseDto companyById = companyService.getCompanyById(companyId);
        return new ResponseEntity<>(companyById,HttpStatus.OK);
    }

    @GetMapping("/")
    public ResponseEntity<List<CompanyResponseDto>> getAllCompanies() {
        List<CompanyResponseDto> allCompanies = companyService.getAllCompanies();
        return new ResponseEntity<>(allCompanies,HttpStatus.OK);
    }

    @DeleteMapping("/{companyId}")
    public ResponseEntity<ApiResponse> deleteCompany(@PathVariable Long companyId){

        companyService.deleteCompany(companyId);

        return new ResponseEntity<>(new ApiResponse
                ("Company Deleted Successfully",true, LocalDateTime.now()),HttpStatus.OK);
    }




}
