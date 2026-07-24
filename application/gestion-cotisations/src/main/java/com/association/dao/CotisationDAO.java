package com.association.dao;

import com.association.model.Cotisation;
import com.association.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class CotisationDAO extends GenericDAO<Cotisation> {

    public CotisationDAO() {
        super(Cotisation.class);
    }

    // Trouver toutes les cotisations d'un membre
    public List<Cotisation> findByMembre(Long membreId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT c FROM Cotisation c WHERE c.membre.id = :membreId ORDER BY c.annee DESC, c.mois DESC",
                Cotisation.class)
                     .setParameter("membreId", membreId)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    // Trouver cotisation par membre, mois et année
    public Cotisation findByMembreMoisAnnee(Long membreId, int mois, int annee) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT c FROM Cotisation c WHERE c.membre.id = :membreId " +
                "AND c.mois = :mois AND c.annee = :annee", Cotisation.class)
                     .setParameter("membreId", membreId)
                     .setParameter("mois", mois)
                     .setParameter("annee", annee)
                     .getSingleResult();
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }

    // Trouver les cotisations en retard
    public List<Cotisation> findEnRetard() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT c FROM Cotisation c WHERE c.statut = :statut ORDER BY c.annee ASC, c.mois ASC",
                Cotisation.class)
                     .setParameter("statut", Cotisation.Statut.EN_RETARD)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    // Trouver les cotisations par statut
    public List<Cotisation> findByStatut(Cotisation.Statut statut) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT c FROM Cotisation c WHERE c.statut = :statut", Cotisation.class)
                     .setParameter("statut", statut)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    // Trouver les cotisations par année
    public List<Cotisation> findByAnnee(int annee) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT c FROM Cotisation c WHERE c.annee = :annee ORDER BY c.mois ASC",
                Cotisation.class)
                     .setParameter("annee", annee)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    // Compter les cotisations en retard
    public long countEnRetard() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT COUNT(c) FROM Cotisation c WHERE c.statut = :statut", Long.class)
                     .setParameter("statut", Cotisation.Statut.EN_RETARD)
                     .getSingleResult();
        } finally {
            em.close();
        }
    }

    // Compter les cotisations payées
    public long countPayees() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT COUNT(c) FROM Cotisation c WHERE c.statut = :statut", Long.class)
                     .setParameter("statut", Cotisation.Statut.PAYE)
                     .getSingleResult();
        } finally {
            em.close();
        }
    }
 // Compter par statut
    public long countByStatut(Cotisation.Statut statut) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT COUNT(c) FROM Cotisation c WHERE c.statut = :statut", Long.class)
                     .setParameter("statut", statut)
                     .getSingleResult();
        } finally {
            em.close();
        }
    }
}