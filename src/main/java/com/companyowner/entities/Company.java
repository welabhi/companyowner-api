package com.companyowner.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name="companies")
@NoArgsConstructor
@Getter
@Setter
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long companyId;

    @Column(name= "cvr", unique=true, nullable = false, length = 20)
    private String cvr;

    @Column(name = "profit_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal profitability;

    @Column(name= "phone_number", nullable = false, length = 15)
    private String phoneNumber;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "city",
                    column = @Column(name = "company_city")),
            @AttributeOverride(name = "postalCode",
                    column = @Column(name = "company_postal_code")),
            @AttributeOverride(name = "country",
                    column = @Column(name = "company_country"))
    })
    private Address address;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, orphanRemoval = true, fetch=FetchType.LAZY)
    private Set<Owner> owners = new HashSet<>();

}
