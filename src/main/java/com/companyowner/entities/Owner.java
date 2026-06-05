package com.companyowner.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "owners")
@Getter
@Setter
@NoArgsConstructor
public class Owner {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ownerId;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "cpr", nullable = false, unique = true, length = 20)
    private String cpr;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(
                    name = "city",
                    column = @Column(name = "owner_city")
            ),
            @AttributeOverride(
                    name = "postalCode",
                    column = @Column(name = "owner_postal_code")
            ),
            @AttributeOverride(
                    name = "country",
                    column = @Column(name = "owner_country")
            )
    })
    private Address address;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id")
    private Company company;
}
