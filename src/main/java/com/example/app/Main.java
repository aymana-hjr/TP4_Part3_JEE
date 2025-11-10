package com.example.app;

import com.example.entity.*;
import jakarta.persistence.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("tp4PU");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            // ================================
            // 1️⃣ Création des auteurs
            // ================================
            Author author1 = new Author("John Doe", "USA");
            Author author2 = new Author("Jane Smith", "UK");

            em.persist(author1);
            em.persist(author2);

            // ================================
            // 2️⃣ Création des éditeurs
            // ================================
            Publisher publisher1 = new Publisher("O'Reilly Media", "USA");
            Publisher publisher2 = new Publisher("Pearson", "UK");

            em.persist(publisher1);
            em.persist(publisher2);

            // ================================
            // 3️⃣ Création des catégories
            // ================================
            Category cat1 = new Category();
            cat1.setName("Programming");

            Category cat2 = new Category();
            cat2.setName("Databases");

            em.persist(cat1);
            em.persist(cat2);

            // ================================
            // 4️⃣ Création des livres
            // ================================
            Book book1 = new Book();
            book1.setTitle("Java for Beginners");
            book1.setPrice(49.99);
            book1.setDiscountedPrice(39.99);
            book1.setAuthor(author1);
            book1.setPublisher(publisher1);
            book1.addCategory(cat1); // relation ManyToMany

            Book book2 = new Book();
            book2.setTitle("Mastering SQL");
            book2.setPrice(59.99);
            book2.setDiscountedPrice(49.99);
            book2.setAuthor(author2);
            book2.setPublisher(publisher2);
            book2.addCategory(cat2); // relation ManyToMany

            em.persist(book1);
            em.persist(book2);

            // ================================
            // 5️⃣ Ajout des reviews
            // ================================
            Review review1 = new Review();
            review1.setBook(book1);
            review1.setComment("Excellent introduction à Java !");
            review1.setContent("Ce livre est parfait pour les débutants en Java.");

            Review review2 = new Review();
            review2.setBook(book2);
            review2.setComment("Très complet pour apprendre SQL.");
            review2.setContent("Un guide bien structuré pour maîtriser le SQL avancé.");

            em.persist(review1);
            em.persist(review2);

            // ================================
            // ✅ Validation de la transaction
            // ================================
            em.getTransaction().commit();
            System.out.println("✅ Toutes les entités ont été insérées avec succès !");

            // ================================
            // 6️⃣ TEST : Lecture et affichage
            // ================================
            System.out.println("\n--- 📚 Liste des livres avec auteur, éditeur, et reviews ---");

            List<Book> books = em.createQuery("SELECT b FROM Book b", Book.class).getResultList();
            for (Book b : books) {
                System.out.println("Livre: " + b.getTitle());
                System.out.println("  Auteur: " + b.getAuthor().getName() + " (" + b.getAuthor().getNationality() + ")");
                System.out.println("  Éditeur: " + b.getPublisher().getName() + " - " + b.getPublisher().getCountry());
                System.out.println("  Prix: " + b.getPrice() + " | Remisé: " + b.getDiscountedPrice());

                if (!b.getReviews().isEmpty()) {
                    System.out.println("  💬 Avis :");
                    for (Review r : b.getReviews()) {
                        System.out.println("     - " + r.getComment() + " → " + r.getContent());
                    }
                } else {
                    System.out.println("  Aucun avis disponible.");
                }
                System.out.println();
            }

        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            if (em.isOpen()) em.close();
            emf.close();
        }
    }
}
