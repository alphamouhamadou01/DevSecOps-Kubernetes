package com.association.dao;

import com.association.model.Amende;
import com.association.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class AmendeDAO extends GenericDAO<Amende> {

    public AmendeDAO() {
        super(Amende.class);
    }

    // Trouver toutes les amendes d'un membre
    public List<Amende> findByMembre(Long membreId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT a FROM Amende a WHERE a.membre.id = :membreId ORDER BY a.dateGeneration DESC",
                Amende.class)
                     .setParameter("membreId", membreId)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    // Trouver les amendes non payées d'un membre
    public List<Amende> findNonPayeesByMembre(Long membreId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT a FROM Amende a WHERE a.membre.id = :membreId " +
                "AND a.statutPaiement = :statut ORDER BY a.dateGeneration DESC",
                Amende.class)
                     .setParameter("membreId", membreId)
                     .setParameter("statut", Amende.StatutPaiement.NON_PAYE)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    // Trouver toutes les amendes non payées
    public List<Amende> findAllNonPayees() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT a FROM Amende a WHERE a.statutPaiement = :statut " +
                "ORDER BY a.dateGeneration DESC",
                Amende.class)
                     .setParameter("statut", Amende.StatutPaiement.NON_PAYE)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    // Vérifier si une amende existe déjà pour une cotisation
    public boolean existsForCotisation(Long cotisationId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Long count = em.createQuery(
                "SELECT COUNT(a) FROM Amende a WHERE a.cotisation.id = :cotisationId",
                Long.class)
                     .setParameter("cotisationId", cotisationId)
                     .getSingleResult();
            return count > 0;
        } finally {
            em.close();
        }
    }

    // Compter les amendes non payées
    public long countNonPayees() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT COUNT(a) FROM Amende a WHERE a.statutPaiement = :statut",
                Long.class)
                     .setParameter("statut", Amende.StatutPaiement.NON_PAYE)
                     .getSingleResult();
        } finally {
            em.close();
        }
    }
}