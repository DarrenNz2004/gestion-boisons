package org.example.app_gestion_boisons.repository;

import org.example.app_gestion_boisons.entity.Vente;
import org.example.app_gestion_boisons.util.JpaUtil;
import jakarta.persistence.EntityManager;

import java.util.List;

public class VenteRepository {
    public List<Vente> findAll() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT v FROM Vente v", Vente.class).getResultList();
        } finally {
            em.close();
        }
    }

    public Vente findById(Long id) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.find(Vente.class, id);
        } finally {
            em.close();
        }
    }

    public void save(Vente vente) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            if (vente.getId() == null) {
                em.persist(vente);
            } else {
                em.merge(vente);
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
            Vente vente = em.find(Vente.class, id);
            if (vente != null) {
                em.remove(vente);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}