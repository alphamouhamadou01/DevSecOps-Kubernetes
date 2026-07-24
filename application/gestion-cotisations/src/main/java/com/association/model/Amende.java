package com.association.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "amende")
public class Amende {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "montant", nullable = false, precision = 10, scale = 2)
    private BigDecimal montant;

    @Column(name = "date_generation", nullable = false)
    private LocalDate dateGeneration;

    @Enumerated(EnumType.STRING)
    @Column(name = "statut_paiement")
    private StatutPaiement statutPaiement = StatutPaiement.NON_PAYE;

    @Column(name = "created_at")
    private LocalDate createdAt;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "membre_id", nullable = false)
    private Membre membre;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cotisation_id")
    private Cotisation cotisation;

    // Énumération
    public enum StatutPaiement { PAYE, NON_PAYE }

    // Constructeurs
    public Amende() {}

    public Amende(BigDecimal montant, LocalDate dateGeneration, Membre membre, Cotisation cotisation) {
        this.montant = montant;
        this.dateGeneration = dateGeneration;
        this.membre = membre;
        this.cotisation = cotisation;
        this.statutPaiement = StatutPaiement.NON_PAYE;
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public BigDecimal getMontant() { return montant; }
    public void setMontant(BigDecimal montant) { this.montant = montant; }

    public LocalDate getDateGeneration() { return dateGeneration; }
    public void setDateGeneration(LocalDate dateGeneration) { this.dateGeneration = dateGeneration; }

    public StatutPaiement getStatutPaiement() { return statutPaiement; }
    public void setStatutPaiement(StatutPaiement statutPaiement) { this.statutPaiement = statutPaiement; }

    public LocalDate getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDate createdAt) { this.createdAt = createdAt; }

    public Membre getMembre() { return membre; }
    public void setMembre(Membre membre) { this.membre = membre; }

    public Cotisation getCotisation() { return cotisation; }
    public void setCotisation(Cotisation cotisation) { this.cotisation = cotisation; }

    @Override
    public String toString() {
        return "Amende{id=" + id + ", montant=" + montant + ", statut=" + statutPaiement + "}";
    }
}