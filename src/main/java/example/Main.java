package example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {
    public static void main(String[] args) {
        // Crear el EntityManagerFactory a partir de persistence.xml
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPU");
        EntityManager em = emf.createEntityManager();

        // Persistir un par de usuarios
        em.getTransaction().begin();
        User user = new User("Alice");
        em.persist(user);
        em.getTransaction().commit();

        em.getTransaction().begin();
        User user2 = new User("Bob");
        em.persist(user2);
        em.getTransaction().commit();

        // Leer el usuario de la base de datos
        User found = em.find(User.class, user.getId());
        System.out.println("Usuario encontrado: " + found.getName());

        // Listar todos los usuarios
        em.createQuery("SELECT u FROM User u", User.class)
          .getResultList()
          .forEach(u -> System.out.println("Usuario: " + u.getName()));

        em.close();
        emf.close();
    }
}
