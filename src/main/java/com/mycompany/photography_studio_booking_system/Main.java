package com.mycompany.photography_studio_booking_system;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("studio_photography");

        try {
            seedBranchesAndPackages(emf);
            seedPeopleAndPhones(emf);
            seedBookingsAndPayments(emf);
            System.out.println("All tables seeded successfully with at least 2 records each.");
        } finally {
            emf.close();
        }
    }
public static void seedBranchesAndPackages(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            Branch b1 = new Branch("01011112222", "Cairo", "Nasr City", "Abbas El-Akkad");
            Branch b2 = new Branch("01033334444", "Giza", "Dokki", "El-Tahrir St");
            em.persist(b1);
            em.persist(b2);

            Packages p1 = new Packages("Wedding Session", new BigDecimal("4500.00"));
            Packages p2 = new Packages("Portrait Session", new BigDecimal("1500.00"));
            em.persist(p1);
            em.persist(p2);

            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

public static void seedPeopleAndPhones(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            // Clients (2 records -> stored in both person and client tables)
            Client c1 = new Client(
                    LocalDate.of(2002, 4, 15),
                    "Male",
                    "Karim",
                    "Samir",
                    "Hassan",
                    LocalDate.of(2026, 10, 1),
                    "client1@example.com"
            );

            Client c2 = new Client(
                    LocalDate.of(2001, 8, 22),
                    "Female",
                    "Nour",
                    "Adel",
                    "Mahmoud",
                    LocalDate.of(2026, 10, 5),
                    "client2@example.com"
            );

            em.persist(c1);
            em.persist(c2);
            em.flush(); // Ensures generated person_id values are available immediately

            // Employees (2 records -> stored in both person and employee tables)
            Branch b1 = em.find(Branch.class, 1);
            Branch b2 = em.find(Branch.class, 2);

            Employee e1 = new Employee(
                    LocalDate.of(1999, 1, 1),
                    "Male",
                    "Youssef",
                    "Tarek",
                    "Saeed",
                    "29901011234567",
                    "Lead Photographer",
                    "Cairo",
                    "Heliopolis",
                    "Al-Ahram St",
                    b1
            );

            Employee e2 = new Employee(
                    LocalDate.of(1998, 5, 5),
                    "Female",
                    "Salma",
                    "Hany",
                    "Kamal",
                    "29805057654321",
                    "Photo Editor",
                    "Giza",
                    "Mohandessin",
                    "Lebanon St",
                    b2
            );

            em.persist(e1);
            em.persist(e2);
            em.flush();

            // Person_Phone (at least 2 records)
            Person_Phone ph1 = new Person_Phone(c1, "01110001111");
            Person_Phone ph2 = new Person_Phone(e1, "01220002222");
            em.persist(ph1);
            em.persist(ph2);

            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

public static void seedBookingsAndPayments(EntityManagerFactory emf) {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            Client c1 = em.find(Client.class, 1);
            Client c2 = em.find(Client.class, 2);

            Packages p1 = em.find(Packages.class, 1);
            Packages p2 = em.find(Packages.class, 2);

            Branch b1 = em.find(Branch.class, 1);
            Branch b2 = em.find(Branch.class, 2);

            Employee e1 = em.find(Employee.class, 3);
            Employee e2 = em.find(Employee.class, 4);

            Booking bk1 = new Booking(
                    LocalDateTime.of(2026, 12, 15, 14, 0),
                    LocalDateTime.of(2026, 12, 15, 18, 0),
                    LocalDate.of(2026, 12, 15),
                    LocalDate.of(2026, 11, 20),
                    "Confirmed",
                    "Cairo",
                    "New Cairo",
                    "90th Street",
                    c1,
                    p1,
                    b1
            );

            Booking bk2 = new Booking(
                    LocalDateTime.of(2026, 12, 18, 11, 0),
                    LocalDateTime.of(2026, 12, 18, 13, 0),
                    LocalDate.of(2026, 12, 18),
                    LocalDate.of(2026, 11, 25),
                    "Pending",
                    "Giza",
                    "Sheikh Zayed",
                    "Central Axis",
                    c2,
                    p2,
                    b2
            );
   
            e1.assignBooking(bk1);
            e2.assignBooking(bk2);

            em.persist(bk1);
            em.persist(bk2);
            em.flush();

            Payment pay1 = new Payment(new BigDecimal("2000.00"), "Cash", LocalDate.of(2026, 11, 20), bk1);
            Payment pay2 = new Payment(new BigDecimal("1500.00"), "Card", LocalDate.of(2026, 11, 25), bk2);

            em.persist(pay1);
            em.persist(pay2);

            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}