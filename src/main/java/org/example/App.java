package org.example;

import org.example.joined.*;
import org.example.singletable.*;
import org.example.tableperclass.*;
import org.h2.tools.Server;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        try {
            Server h2Instance = Server.createWebServer("-web", "-webAllowOthers", "-webPort", "8082").start();
            System.out.println("Remote Access: " + h2Instance.getURL());

            EntityManagerFactory factory = Persistence.createEntityManagerFactory("hibernate-inheritance");

            execute(factory, "SINGLE_TABLE", em -> {
                em.persist(new Voiture("Renault", "Clio", LocalDate.of(2020, 5, 15), 15000.0, 5, true, "Essence"));
                em.persist(new Moto("Honda", "CBR", LocalDate.of(2021, 7, 20), 12000.0, 600, "Manuelle"));
            });

            execute(factory, "JOINED", em -> {
                em.persist(new Developpeur("Dupont", "Jean", "jean@ex.com", LocalDate.of(2019, 5, 15), "Java", "Backend", 5));
                em.persist(new Manager("Dubois", "Pierre", "pierre@ex.com", LocalDate.of(2018, 7, 20), "IT", 10, 5000.0));
            });

            execute(factory, "TABLE_PER_CLASS", em -> {
                em.persist(new Livre("Le Seigneur des Anneaux", 25.99, "Fantasy", "Tolkien", "978-207", 1200, "Pocket"));
                em.persist(new Electronique("Smartphone S21", 899.99, "Samsung", "S21", "Samsung", 24, "8Go RAM"));
            });

            System.out.println("\n[Persistence Layer Active] - Press Enter to terminate.");
            new Scanner(System.in).nextLine();

            factory.close();
            h2Instance.stop();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private static void execute(EntityManagerFactory emf, String context, java.util.function.Consumer<EntityManager> task) {
        System.out.println("Processing Context: " + context);
        EntityManager manager = emf.createEntityManager();
        EntityTransaction transaction = manager.getTransaction();
        try {
            transaction.begin();
            task.accept(manager);
            transaction.commit();
        } catch (Exception ex) {
            if (transaction.isActive()) transaction.rollback();
            System.err.println("Transaction failed in " + context + ": " + ex.getMessage());
        } finally {
            manager.close();
        }
    }
}