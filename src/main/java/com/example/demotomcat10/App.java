package com.example.demotomcat10;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class App {

    public static void main(String[] args) {

        // 1. Create the EntityManagerFactory using the persistence unit name
        // defined in META-INF/persistence.xml.
        // This is the standard JPA way to bootstrap.
        EntityManagerFactory entityManagerFactory = null;

        try {
            // Note: Replace "my-jpa-unit" with the actual name from your persistence.xml
            entityManagerFactory = Persistence.createEntityManagerFactory("myPersistenceUnit");

            // 2. Initialize EntityManager (similar to Hibernate Session)
            EntityManager entityManager = entityManagerFactory.createEntityManager();

            // 3. Start a transaction (similar to Hibernate beginTransaction)
            EntityTransaction transaction = entityManager.getTransaction();
            transaction.begin();

            // 4. Create the User entity
            Product product = new Product();
            product.setName("harit product");
            // 5. Persist the object using the standard JPA persist() method
            entityManager.persist(product);

            // 6. Commit the transaction
            transaction.commit();

            System.out.println("New song persisted successfully using JPA!");

            // Clean up resources
            entityManager.close();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (entityManagerFactory != null) {
                // Ensure the factory is closed when the application exits
                entityManagerFactory.close();
            }
        }


    }

}