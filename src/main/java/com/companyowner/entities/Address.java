package com.companyowner.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class Address {
    @Column(name= "city", nullable = false, length = 20)
    private String city;

    @Column(name= "postal_code", nullable = false, length = 10)
    private String postalCode;

    @Column(name= "country", nullable = false, length = 20)
    private String country;
}
