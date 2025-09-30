package com.personasphere.server.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "communities")
public class Community {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String description;

    // This sets up the relationship: Many communities can be created by One user.
    @ManyToOne(fetch = FetchType.LAZY) 
    @JoinColumn(name = "creator_id", nullable = false) // This is the foreign key column.
    private User creator;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
}