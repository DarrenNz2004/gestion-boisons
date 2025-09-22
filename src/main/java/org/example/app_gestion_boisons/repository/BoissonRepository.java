package org.example.app_gestion_boisons.repository;

import org.example.app_gestion_boisons.entity.Boisson;
import org.example.app_gestion_boisons.util.JpaUtil;
import jakarta.persistence.EntityManager;

import java.util.List;

public class BoissonRepository {
    public List<Boisson> findAll() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT b FROM Boisson b", Boisson.class).getResultList();
        } finally {
            em.close();
        }
    }

    public Boisson findById(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.find(Boisson.class, id);
        } finally {
            em.close();
        }
    }

    public void save(Boisson boisson) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            if (boisson.getId() == null) {
                em.persist(boisson);
            } else {
                em.merge(boisson);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Boisson boisson = em.find(Boisson.class, id);
            if (boisson != null) {
                em.remove(boisson);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}