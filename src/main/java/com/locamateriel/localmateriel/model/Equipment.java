package com.locamateriel.localmateriel.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "equipments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Equipment {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String categorie;

    @Column(nullable = false)
    private BigDecimal prixJournalier;

    private String image;

    private Boolean disponible = true;

    @Column(updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}