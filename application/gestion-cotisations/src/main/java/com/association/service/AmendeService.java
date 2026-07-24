package com.association.service;

import com.association.dao.AmendeDAO;
import com.association.dao.CotisationDAO;
import com.association.dao.MembreDAO;
import com.association.model.Amende;
import com.association.model.Cotisation;
import com.association.model.Membre;
import com.association.util.EmailUtil;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class AmendeService {

    private AmendeDAO amendeDAO = new AmendeDAO();
    private CotisationDAO cotisationDAO = new CotisationDAO();
    private MembreDAO membreDAO = new MembreDAO();

    public static final BigDecimal MONTANT_AMENDE = new BigDecimal("1000");

    // Générer une amende pour une cotisation en retard
    public Amende genererAmende(Long cotisationId) {
        Cotisation cotisation = cotisationDAO.findById(cotisationId);
        if (cotisation == null) {
            throw new RuntimeException("Cotisation introuvable !");
        }

        if (amendeDAO.existsForCotisation(cotisationId)) {
            throw new RuntimeException("Une amende existe déjà pour cette cotisation !");
        }

        Amende amende = new Amende();
        amende.setMontant(MONTANT_AMENDE);
        amende.setDateGeneration(LocalDate.now());
        amende.setStatutPaiement(Amende.StatutPaiement.NON_PAYE);
        amende.setMembre(cotisation.getMembre());
        amende.setCotisation(cotisation);
        amende.setCreatedAt(LocalDate.now());

        Amende saved = amendeDAO.save(amende);

        // Envoyer email notification amende
        try {
            EmailUtil.envoyerEmailAmende(
                cotisation.getMembre().getEmail(),
                cotisation.getMembre().getNomComplet(),
                MONTANT_AMENDE.toString(),
                cotisation.getMois(),
                cotisation.getAnnee()
            );
        } catch (Exception e) {
            System.err.println("Email amende non envoyé : " + e.getMessage());
        }

        return saved;
    }

    // Payer une amende
    public Amende payerAmende(Long amendeId) {
        Amende amende = amendeDAO.findById(amendeId);
        if (amende == null) {
            throw new RuntimeException("Amende introuvable !");
        }
        if (amende.getStatutPaiement() == Amende.StatutPaiement.PAYE) {
            throw new RuntimeException("Cette amende est déjà payée !");
        }

        amende.setStatutPaiement(Amende.StatutPaiement.PAYE);
        Amende updated = amendeDAO.update(amende);

        // Envoyer email confirmation paiement amende
        try {
            EmailUtil.envoyerEmailAmendePayee(
                amende.getMembre().getEmail(),
                amende.getMembre().getNomComplet(),
                amende.getMontant().toString()
            );
        } catch (Exception e) {
            System.err.println("Email amende payée non envoyé : " + e.getMessage());
        }

        return updated;
    }

    // Générer automatiquement les amendes pour tous les retards
    public int genererAmendesAutomatiques() {
        List<Cotisation> cotisationsEnRetard = cotisationDAO.findEnRetard();
        int count = 0;

        for (Cotisation cotisation : cotisationsEnRetard) {
            if (!amendeDAO.existsForCotisation(cotisation.getId())) {
                Amende amende = new Amende();
                amende.setMontant(MONTANT_AMENDE);
                amende.setDateGeneration(LocalDate.now());
                amende.setStatutPaiement(Amende.StatutPaiement.NON_PAYE);
                amende.setMembre(cotisation.getMembre());
                amende.setCotisation(cotisation);
                amende.setCreatedAt(LocalDate.now());
                amendeDAO.save(amende);

                // Envoyer email notification amende
                try {
                    EmailUtil.envoyerEmailAmende(
                        cotisation.getMembre().getEmail(),
                        cotisation.getMembre().getNomComplet(),
                        MONTANT_AMENDE.toString(),
                        cotisation.getMois(),
                        cotisation.getAnnee()
                    );
                } catch (Exception e) {
                    System.err.println("Email amende auto non envoyé : " + e.getMessage());
                }

                count++;
            }
        }
        return count;
    }

    // Obtenir les amendes d'un membre
    public List<Amende> getAmendesMembre(Long membreId) {
        return amendeDAO.findByMembre(membreId);
    }

    // Obtenir les amendes non payées d'un membre
    public List<Amende> getAmendesNonPayeesMembre(Long membreId) {
        return amendeDAO.findNonPayeesByMembre(membreId);
    }

    // Obtenir toutes les amendes non payées
    public List<Amende> getToutesAmendesNonPayees() {
        return amendeDAO.findAllNonPayees();
    }

    // Obtenir toutes les amendes
    public List<Amende> getToutesAmendes() {
        return amendeDAO.findAll();
    }

    // Trouver par ID
    public Amende findById(Long id) {
        return amendeDAO.findById(id);
    }

    // Compter les amendes non payées
    public long countNonPayees() {
        return amendeDAO.countNonPayees();
    }
}