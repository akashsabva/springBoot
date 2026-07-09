package com.codewithsky.store.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@ToString
@NoArgsConstructor
@Entity
@Table(name = "HB_TAGS")
public class Tag {

    public Tag(String NAME) {
        this.NAME = NAME;
    }

    @Id
    @Column(name = "ID")
    private Integer ID;

    @Column(name = "NAME")
    private String NAME;

    @ManyToMany(mappedBy = "tags")
    @ToString.Exclude
    private Set<User> users = new HashSet<>();

};
