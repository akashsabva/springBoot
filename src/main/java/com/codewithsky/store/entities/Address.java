package com.codewithsky.store.entities;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "HB_ADDRESSES")
public class Address {

    @Id
    @Column(name = "ID")
    private Integer ID;

    @Column(nullable = false, name = "STREET")
    private String STREET;

    @Column(nullable = false, name = "CITY")
    private String CITY;

    @Column(nullable = false, name = "ZIP")
    private String ZIP;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "HB_USER_ID")
    @ToString.Exclude
    private User user;

}
