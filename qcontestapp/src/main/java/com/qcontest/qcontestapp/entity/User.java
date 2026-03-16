package com.qcontest.qcontestapp.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    private Integer totalScore=0;

    @OneToMany(mappedBy = "creator")
    private List<Contest> createdContests = new ArrayList<>();

    @OneToMany(mappedBy = "user")
    private List<ContestHistory> contestHistories = new ArrayList<>();

    public User(String username, String email) {
        this.username = username;
        this.email = email;
    }
}
