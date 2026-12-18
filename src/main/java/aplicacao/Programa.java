package aplicacao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import dominio.Pessoa;

public class Programa {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("exemplo-jpa");
        EntityManager em = emf.createEntityManager();

        try {
            // 1) Inserir: o id é null porque será gerado pelo banco
            Pessoa p1 = new Pessoa(null, "Carlos da Silva", "carlos@gmail.com");
            Pessoa p2 = new Pessoa(null, "Joaquim Torres", "joaquim@gmail.com");
            Pessoa p3 = new Pessoa(null, "Ana Maria", "ana@gmail.com");

            em.getTransaction().begin();
            em.persist(p1);
            em.persist(p2);
            em.persist(p3);
            em.getTransaction().commit();

            // Esvazia o contexto de persistência para que a busca vá de fato ao banco
            em.clear();

            System.out.println("\n=== Pessoas cadastradas ===");
            listar(em);

            // 2) Buscar por id
            Pessoa encontrada = em.find(Pessoa.class, p2.getId());
            System.out.println("\n=== Busca pelo id " + p2.getId() + " ===");
            System.out.println(encontrada);

            // 3) Remover: o objeto precisa estar monitorado pelo EntityManager
            em.getTransaction().begin();
            em.remove(encontrada);
            em.getTransaction().commit();

            System.out.println("\n=== Após remover o id " + p2.getId() + " ===");
            listar(em);

            System.out.println("\nPronto!");
        } finally {
            em.close();
            emf.close();
        }
    }

    private static void listar(EntityManager em) {
        List<Pessoa> pessoas = em
                .createQuery("select p from Pessoa p order by p.id", Pessoa.class)
                .getResultList();
        pessoas.forEach(System.out::println);
    }
}
