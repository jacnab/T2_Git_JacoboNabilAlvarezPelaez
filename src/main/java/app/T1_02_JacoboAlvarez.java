package app;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import model.Usuario;

public class T1_02_JacoboAlvarez {

    private static void apagarLogsHibernate() {
        Logger.getLogger("org.hibernate").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.jpa").setLevel(Level.OFF);
        Logger.getLogger("org.hibernate.engine").setLevel(Level.OFF);

        Logger.getLogger("").setLevel(Level.SEVERE);
    }

    public static void main(String[] args) {

        apagarLogsHibernate();

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("mysqlconex");
        EntityManager em = emf.createEntityManager();

        try {
            // JPQL simple
            List<Usuario> lista =
                    em.createQuery("SELECT u FROM Usuario u", Usuario.class)
                      .getResultList();

            System.out.println(" ============================================== ");
            System.out.println("         LISTADO DE USUARIOS");
            System.out.println(" ============================================== ");

            for (Usuario u : lista) {
                System.out.println(" ---------------------------------------------- ");
                System.out.println("Código : " + u.getCodUsua());
                System.out.println("Nombre : " + u.getNomUsua() + " " + u.getApeUsua());
                System.out.println("Tipo   : " + u.getIdTipo()); // <-- SOLO CÓDIGO
                System.out.println("Estado : " + u.getEstUsua());
            }

            System.out.println(" ============================================== ");
            System.out.println("Total registros: " + lista.size());

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            em.close();
            emf.close();
        }
    }

}
