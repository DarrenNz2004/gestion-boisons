package org.example.app_gestion_boisons.repository;

import org.example.app_gestion_boisons.entity.User;
import org.example.app_gestion_boisons.util.JpaUtil;
import jakarta.persistence.EntityManager;

public class UserRepository {
    public User findByUsername(String username) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            return em.createQuery("SELECT u FROM User u WHERE u.username = :username", User.class)
                    .setParameter("username", username)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }

    public void save(User user) {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            if (user.getId() == null) {
                em.persist(user);
            } else {
                em.merge(user);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void initializeDefaultUser() {
        EntityManager em = JpaUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword("admin");
            admin.setRole("ADMIN");
            em.persist(admin);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}