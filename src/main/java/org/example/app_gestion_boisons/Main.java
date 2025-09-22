package org.example.app_gestion_boisons;

import org.example.app_gestion_boisons.entity.Boisson;
import org.example.app_gestion_boisons.entity.Categorie;
import org.example.app_gestion_boisons.entity.User;
import org.example.app_gestion_boisons.entity.Vente;
import org.example.app_gestion_boisons.repository.BoissonRepository;
import org.example.app_gestion_boisons.repository.CategorieRepository;
import org.example.app_gestion_boisons.repository.UserRepository;
import org.example.app_gestion_boisons.repository.VenteRepository;
import org.example.app_gestion_boisons.util.JpaUtil;

import jakarta.persistence.EntityManager;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        // Initialiser les repositories
        UserRepository userRepository = new UserRepository();
        CategorieRepository categorieRepository = new CategorieRepository();
        BoissonRepository boissonRepository = new BoissonRepository();
        VenteRepository venteRepository = new VenteRepository();

        // Créer un EntityManager pour vérifier que les tables sont créées
        EntityManager em = JpaUtil.getEntityManager();
        em.close(); // Les tables sont créées automatiquement grâce à hibernate.hbm2ddl.auto=update

        // Insérer des utilisateurs
        User admin = new User();
        admin.setUsername("admin");
        admin.setPassword("admin");
        admin.setRole("ADMIN");
        userRepository.save(admin);

        User user = new User();
        user.setUsername("user");
        user.setPassword("user");
        user.setRole("USER");
        userRepository.save(user);

        // Insérer des catégories
        Categorie soda = new Categorie();
        soda.setNom("Soda");
        categorieRepository.save(soda);

        Categorie jus = new Categorie();
        jus.setNom("Jus");
        categorieRepository.save(jus);

        Categorie eau = new Categorie();
        eau.setNom("Eau");
        categorieRepository.save(eau);

        // Insérer des boissons
        Boisson cola = new Boisson();
        cola.setNom("Cola");
        cola.setPrix(2.5);
        cola.setCategorie(soda);
        boissonRepository.save(cola);

        Boisson limonade = new Boisson();
        limonade.setNom("Limonade");
        limonade.setPrix(2.0);
        limonade.setCategorie(soda);
        boissonRepository.save(limonade);

        Boisson jusOrange = new Boisson();
        jusOrange.setNom("Jus d'orange");
        jusOrange.setPrix(3.0);
        jusOrange.setCategorie(jus);
        boissonRepository.save(jusOrange);

        Boisson jusPomme = new Boisson();
        jusPomme.setNom("Jus de pomme");
        jusPomme.setPrix(2.8);
        jusPomme.setCategorie(jus);
        boissonRepository.save(jusPomme);

        Boisson eauPlate = new Boisson();
        eauPlate.setNom("Eau plate");
        eauPlate.setPrix(1.5);
        eauPlate.setCategorie(eau);
        boissonRepository.save(eauPlate);

        // Insérer des ventes
        Vente vente1 = new Vente();
        vente1.setBoisson(cola);
        vente1.setQuantite(2);
        vente1.setDateVente(LocalDateTime.now());
        venteRepository.save(vente1);

        Vente vente2 = new Vente();
        vente2.setBoisson(jusOrange);
        vente2.setQuantite(1);
        vente2.setDateVente(LocalDateTime.now().minusDays(1));
        venteRepository.save(vente2);

        Vente vente3 = new Vente();
        vente3.setBoisson(limonade);
        vente3.setQuantite(3);
        vente3.setDateVente(LocalDateTime.now().minusDays(2));
        venteRepository.save(vente3);

        Vente vente4 = new Vente();
        vente4.setBoisson(eauPlate);
        vente4.setQuantite(5);
        vente4.setDateVente(LocalDateTime.now().minusDays(3));
        venteRepository.save(vente4);

        System.out.println("Données de test insérées avec succès.");

        // Fermer l'EntityManagerFactory
        JpaUtil.close();
    }
}