package app;

import java.time.LocalDate;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import model.Usuario;

public class registrarUsuario {
    private static void apagarLogsHibernate() {
        Logger.getLogger("org.hibernate").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.jpa").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.engine").setLevel(Level.OFF);
        Logger root = Logger.getLogger("");
        root.setLevel(Level.SEVERE);

    }

    private static void imprimirUsuario(Usuario u) {
        System.out.println("USUARIO REGISTRADO");
        System.out.println("Código      : " + u.getCodUsua());
        System.out.println("Nombre      : " + u.getNomUsua());
        System.out.println("Apellido    : " + u.getApeUsua());
        System.out.println("Correo      : " + u.getUsrUsua());
        System.out.println("Clave       : " + u.getClaUsua());
        System.out.println("Fecha nac.  : " + u.getFnaUsua());
        System.out.println("Tipo        : " + u.getIdTipo());
        System.out.println("Estado      : " + u.getEstUsua());
    }



    public static void main(String[] args) {
        apagarLogsHibernate();
        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("mysqlconex");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();
            Usuario u = new Usuario(
                    "Jacobo",
                    "Alvarez",
                    "jacalvp@gmail.com",
                    "123456",
                    LocalDate.of(2010, 1, 1),
                    1,
                    1
            );

            em.persist(u);
            em.getTransaction().commit();
            imprimirUsuario(u);

        } catch (Exception e) {
            if (em.getTransaction().isActive())
                em.getTransaction().rollback();

            System.out.println("ERROR: " + e.getMessage());

        } finally {
            em.close();
            emf.close();
        }
    }

}
