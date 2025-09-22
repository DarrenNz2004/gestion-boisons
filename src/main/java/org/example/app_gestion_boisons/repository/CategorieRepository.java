package org.example.app_gestion_boisons.repository;


import org.example.app_gestion_boisons.entity.Categorie;
import org.example.app_gestion_boisons.util.JpaUtil;
import jakarta.persistence.EntityManager;

import java.util.List;

public class CategorieRepository {
    public void save(Categorie categorie) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            if (categorie.getId() == null) {
                em.persist(categorie);
            } else {
                em.merge(categorie);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public Categorie findById(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.find(Categorie.class, id);
        } finally {
            em.close();
        }
    }

    public void delete(Categorie categorie) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            categorie = em.merge(categorie); // Assure que l'entité est gérée
            em.remove(categorie);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

    public java.util.List<Categorie> findAll() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT c FROM Categorie c", Categorie.class).getResultList();
        } finally {
            em.close();
        }
    }
}