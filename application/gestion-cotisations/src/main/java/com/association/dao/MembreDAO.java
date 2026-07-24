package com.association.dao;

import com.association.model.Membre;
import com.association.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import java.util.List;

public class MembreDAO extends GenericDAO<Membre> {

    public MembreDAO() {
        super(Membre.class);
    }

    // Trouver par email
    public Membre findByEmail(String email) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT m FROM Membre m WHERE m.email = :email", Membre.class)
                     .setParameter("email", email)
                     .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    // Trouver par numéro
    public Membre findByNumero(String numero) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT m FROM Membre m WHERE m.numero = :numero", Membre.class)
                     .setParameter("numero", numero)
                     .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    // Trouver tous les membres actifs
    public List<Membre> findAllActifs() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT m FROM Membre m WHERE m.statut = :statut", Membre.class)
                     .setParameter("statut", Membre.Statut.ACTIF)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    // Trouver avec pagination
    public List<Membre> findAllPagine(int page, int taille) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT m FROM Membre m ORDER BY m.nom ASC", Membre.class)
                     .setFirstResult((page - 1) * taille)
                     .setMaxResults(taille)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    // Rechercher par nom ou prénom avec pagination
    public List<Membre> rechercherPagine(String motCle, int page, int taille) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            String pattern = "%" + motCle.toLowerCase() + "%";
            return em.createQuery(
                "SELECT m FROM Membre m WHERE LOWER(m.nom) LIKE :pattern " +
                "OR LOWER(m.prenom) LIKE :pattern " +
                "OR LOWER(m.email) LIKE :pattern " +
                "OR LOWER(m.numero) LIKE :pattern ORDER BY m.nom ASC", Membre.class)
                     .setParameter("pattern", pattern)
                     .setFirstResult((page - 1) * taille)
                     .setMaxResults(taille)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    // Compter résultats recherche
    public long countRecherche(String motCle) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            String pattern = "%" + motCle.toLowerCase() + "%";
            return em.createQuery(
                "SELECT COUNT(m) FROM Membre m WHERE LOWER(m.nom) LIKE :pattern " +
                "OR LOWER(m.prenom) LIKE :pattern " +
                "OR LOWER(m.email) LIKE :pattern " +
                "OR LOWER(m.numero) LIKE :pattern", Long.class)
                     .setParameter("pattern", pattern)
                     .getSingleResult();
        } finally {
            em.close();
        }
    }

    // Rechercher par nom ou prénom
    public List<Membre> rechercher(String motCle) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            String pattern = "%" + motCle.toLowerCase() + "%";
            return em.createQuery(
                "SELECT m FROM Membre m WHERE LOWER(m.nom) LIKE :pattern " +
                "OR LOWER(m.prenom) LIKE :pattern " +
                "OR LOWER(m.email) LIKE :pattern " +
                "OR LOWER(m.numero) LIKE :pattern", Membre.class)
                     .setParameter("pattern", pattern)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    // Compter les membres actifs
    public long countActifs() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT COUNT(m) FROM Membre m WHERE m.statut = :statut", Long.class)
                     .setParameter("statut", Membre.Statut.ACTIF)
                     .getSingleResult();
        } finally {
            em.close();
        }
    }

    // Activer / Désactiver un membre
    public void toggleStatut(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Membre membre = em.find(Membre.class, id);
            if (membre != null) {
                if (membre.getStatut() == Membre.Statut.ACTIF) {
                    membre.setStatut(Membre.Statut.INACTIF);
                } else {
                    membre.setStatut(Membre.Statut.ACTIF);
                }
                em.merge(membre);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw new RuntimeException("Erreur toggle statut : " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
}