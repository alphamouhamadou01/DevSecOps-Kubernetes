package com.association.dao;

import com.association.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

public abstract class GenericDAO<T> {

    private Class<T> entityClass;

    public GenericDAO(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    // Sauvegarder
    public T save(T entity) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(entity);
            tx.commit();
            return entity;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Erreur lors de la sauvegarde : " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    // Modifier
    public T update(T entity) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            T updated = em.merge(entity);
            tx.commit();
            return updated;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Erreur lors de la modification : " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    // Supprimer
    public void delete(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            T entity = em.find(entityClass, id);
            if (entity != null) {
                em.remove(entity);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw new RuntimeException("Erreur lors de la suppression : " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    // Trouver par ID
    public T findById(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(entityClass, id);
        } finally {
            em.close();
        }
    }

    // Trouver tous
    public List<T> findAll() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT e FROM " + entityClass.getSimpleName() + " e", entityClass)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    // Trouver avec pagination
    public List<T> findAllPagine(int page, int taille) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT e FROM " + entityClass.getSimpleName() + " e", entityClass)
                     .setFirstResult((page - 1) * taille)
                     .setMaxResults(taille)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    // Compter tous
    public long count() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery(
                "SELECT COUNT(e) FROM " + entityClass.getSimpleName() + " e", Long.class)
                     .getSingleResult();
        } finally {
            em.close();
        }
    }

    // Nombre de pages
    public int nombrePages(int taille) {
        long total = count();
        return (int) Math.ceil((double) total / taille);
    }
}