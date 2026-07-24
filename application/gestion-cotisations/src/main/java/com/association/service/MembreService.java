package com.association.service;

import com.association.dao.MembreDAO;
import com.association.model.Membre;
import com.association.util.EmailUtil;
import org.mindrot.jbcrypt.BCrypt;
import java.time.LocalDate;
import java.util.List;

public class MembreService {

    private MembreDAO membreDAO = new MembreDAO();

    // Taille de page par défaut
    public static final int TAILLE_PAGE = 5;

    // Ajouter un membre
    public Membre ajouterMembre(String prenom, String nom, String email,
                                 String dateNaissance, String dateAdhesion,
                                 String motDePasse) {
        if (membreDAO.findByEmail(email) != null) {
            throw new RuntimeException("Un membre avec cet email existe déjà !");
        }

        Membre membre = new Membre();
        membre.setPrenom(prenom);
        membre.setNom(nom);
        membre.setEmail(email);
        membre.setDateNaissance(LocalDate.parse(dateNaissance));
        membre.setDateAdhesion(LocalDate.parse(dateAdhesion));
        membre.setMotDePasse(BCrypt.hashpw(motDePasse, BCrypt.gensalt()));
        membre.setStatut(Membre.Statut.ACTIF);
        membre.setRole(Membre.Role.MEMBRE);
        membre.setNumero(genererNumero());
        membre.setCreatedAt(LocalDate.now());

        Membre saved = membreDAO.save(membre);

        try {
            EmailUtil.envoyerEmailBienvenue(
                email, saved.getNomComplet(), saved.getNumero(), motDePasse);
        } catch (Exception e) {
            System.err.println("Email bienvenue non envoyé : " + e.getMessage());
        }

        return saved;
    }

    // Modifier un membre
    public Membre modifierMembre(Long id, String prenom, String nom,
                                  String email, String dateNaissance) {
        Membre membre = membreDAO.findById(id);
        if (membre == null) {
            throw new RuntimeException("Membre introuvable !");
        }
        membre.setPrenom(prenom);
        membre.setNom(nom);
        membre.setEmail(email);
        membre.setDateNaissance(LocalDate.parse(dateNaissance));
        return membreDAO.update(membre);
    }

    // Supprimer un membre
    public void supprimerMembre(Long id) {
        Membre membre = membreDAO.findById(id);
        if (membre == null) {
            throw new RuntimeException("Membre introuvable !");
        }
        membreDAO.delete(id);
    }

    // Activer / Désactiver
    public void toggleStatut(Long id) {
        membreDAO.toggleStatut(id);
    }

    // Authentifier
    public Membre authentifier(String email, String motDePasse) {
        Membre membre = membreDAO.findByEmail(email);
        if (membre == null) return null;
        if (BCrypt.checkpw(motDePasse, membre.getMotDePasse())) return membre;
        return null;
    }

    // Trouver tous les membres
    public List<Membre> getTousMembres() {
        return membreDAO.findAll();
    }

    // Trouver avec pagination
    public List<Membre> getMembresPagines(int page) {
        return membreDAO.findAllPagine(page, TAILLE_PAGE);
    }

    // Rechercher avec pagination
    public List<Membre> rechercherPagines(String motCle, int page) {
        return membreDAO.rechercherPagine(motCle, page, TAILLE_PAGE);
    }

    // Nombre de pages total
    public int getNombrePages() {
        return membreDAO.nombrePages(TAILLE_PAGE);
    }

    // Nombre de pages recherche
    public int getNombrePagesRecherche(String motCle) {
        long total = membreDAO.countRecherche(motCle);
        return (int) Math.ceil((double) total / TAILLE_PAGE);
    }

    // Trouver les membres actifs
    public List<Membre> getMembresActifs() {
        return membreDAO.findAllActifs();
    }

    // Rechercher
    public List<Membre> rechercher(String motCle) {
        return membreDAO.rechercher(motCle);
    }

    // Trouver par ID
    public Membre findById(Long id) {
        return membreDAO.findById(id);
    }

    // Compter les membres actifs
    public long countActifs() {
        return membreDAO.countActifs();
    }

    // Changer mot de passe
    public void changerMotDePasse(Long id, String ancienMdp, String nouveauMdp) {
        Membre membre = membreDAO.findById(id);
        if (membre == null) {
            throw new RuntimeException("Membre introuvable !");
        }
        if (!BCrypt.checkpw(ancienMdp, membre.getMotDePasse())) {
            throw new RuntimeException("Ancien mot de passe incorrect !");
        }
        membre.setMotDePasse(BCrypt.hashpw(nouveauMdp, BCrypt.gensalt()));
        membreDAO.update(membre);
    }

    // Générer numéro unique
    private String genererNumero() {
        long count = membreDAO.count() + 1;
        return String.format("MBR%04d", count);
    }
}