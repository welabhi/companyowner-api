package com.companyowner.exceptions;

public class ResourceNotFoundException extends RuntimeException{
    private String resourceName;
    private String propertyValue;
    private long propertyId;

    public ResourceNotFoundException(String resourceName, String propertyValue, long propertyId) {
        super(String.format("%s not found with %s : %s",resourceName,propertyValue,propertyId));
        this.resourceName = resourceName;
        this.propertyValue = propertyValue;
        this.propertyId = propertyId;
    }
}
