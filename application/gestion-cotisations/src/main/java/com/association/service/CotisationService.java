package com.association.service;

import com.association.dao.CotisationDAO;
import com.association.dao.MembreDAO;
import com.association.model.Cotisation;
import com.association.model.Membre;
import com.association.util.EmailUtil;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class CotisationService {

    private CotisationDAO cotisationDAO = new CotisationDAO();
    private MembreDAO membreDAO = new MembreDAO();

    public static final BigDecimal MONTANT_COTISATION = new BigDecimal("5000");

    // Enregistrer une cotisation avec statut choisi
    public Cotisation enregistrerCotisation(Long membreId, int mois, int annee,
                                             String modePaiement, String statut) {
        Membre membre = membreDAO.findById(membreId);
        if (membre == null) {
            throw new RuntimeException("Membre introuvable !");
        }

        Cotisation existante = cotisationDAO.findByMembreMoisAnnee(membreId, mois, annee);
        if (existante != null && existante.getStatut() == Cotisation.Statut.PAYE) {
            throw new RuntimeException("Cotisation déjà payée pour ce mois !");
        }

        Cotisation cotisation;
        if (existante != null) {
            cotisation = existante;
        } else {
            cotisation = new Cotisation();
            cotisation.setMembre(membre);
            cotisation.setMois(mois);
            cotisation.setAnnee(annee);
            cotisation.setMontant(MONTANT_COTISATION);
        }

        Cotisation.Statut statutEnum = Cotisation.Statut.valueOf(statut);
        cotisation.setStatut(statutEnum);

        if (statutEnum == Cotisation.Statut.PAYE) {
            cotisation.setDatePaiement(LocalDate.now());
            cotisation.setModePaiement(Cotisation.ModePaiement.valueOf(modePaiement));

            // Envoyer email confirmation paiement
            try {
                EmailUtil.envoyerEmailCotisationPayee(
                    membre.getEmail(),
                    membre.getNomComplet(),
                    mois,
                    annee,
                    MONTANT_COTISATION.toString()
                );
            } catch (Exception e) {
                System.err.println("Email cotisation non envoyé : " + e.getMessage());
            }
        }

        cotisation.setCreatedAt(LocalDate.now());

        if (existante != null) {
            return cotisationDAO.update(cotisation);
        } else {
            return cotisationDAO.save(cotisation);
        }
    }

    // Créer une cotisation en attente
    public Cotisation creerCotisationEnAttente(Long membreId, int mois, int annee) {
        Membre membre = membreDAO.findById(membreId);
        if (membre == null) {
            throw new RuntimeException("Membre introuvable !");
        }

        Cotisation existante = cotisationDAO.findByMembreMoisAnnee(membreId, mois, annee);
        if (existante != null) {
            return existante;
        }

        Cotisation cotisation = new Cotisation();
        cotisation.setMembre(membre);
        cotisation.setMois(mois);
        cotisation.setAnnee(annee);
        cotisation.setMontant(MONTANT_COTISATION);
        cotisation.setStatut(Cotisation.Statut.EN_ATTENTE);
        cotisation.setCreatedAt(LocalDate.now());

        return cotisationDAO.save(cotisation);
    }

    // Marquer une cotisation en retard
    public void marquerEnRetard(Long cotisationId) {
        Cotisation cotisation = cotisationDAO.findById(cotisationId);
        if (cotisation == null) {
            throw new RuntimeException("Cotisation introuvable !");
        }
        cotisation.setStatut(Cotisation.Statut.EN_RETARD);
        cotisationDAO.update(cotisation);
    }

    // Obtenir l'historique d'un membre
    public List<Cotisation> getHistoriqueMembre(Long membreId) {
        return cotisationDAO.findByMembre(membreId);
    }

    // Obtenir toutes les cotisations en retard
    public List<Cotisation> getCotisationsEnRetard() {
        return cotisationDAO.findEnRetard();
    }

    // Obtenir toutes les cotisations
    public List<Cotisation> getToutesCotisations() {
        return cotisationDAO.findAll();
    }

    // Obtenir les cotisations par année
    public List<Cotisation> getCotisationsByAnnee(int annee) {
        return cotisationDAO.findByAnnee(annee);
    }

    // Trouver par ID
    public Cotisation findById(Long id) {
        return cotisationDAO.findById(id);
    }

    // Compter les cotisations en retard
    public long countEnRetard() {
        return cotisationDAO.countEnRetard();
    }

    // Compter les cotisations payées
    public long countPayees() {
        return cotisationDAO.countPayees();
    }
 // Compter les cotisations en attente
    public long countEnAttente() {
        return cotisationDAO.countByStatut(Cotisation.Statut.EN_ATTENTE);
    }
}