package controller;

import java.util.List;

import entity.Autor;
import entity.Editora;
import entity.Livro;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public final class App {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("biblioteca");
		EntityManager em = emf.createEntityManager();

		try {
			em.getTransaction().begin();

			Autor autor1 = new Autor("George Orwell");
			Autor autor2 = new Autor("Aldous Huxley");
			Editora editora = new Editora("Companhia das Letras");
			Livro livro = new Livro("1984", editora);
			livro.adicionarAutor(autor1);
			livro.adicionarAutor(autor2);

			em.persist(autor1);
			em.persist(autor2);
			em.persist(editora);
			em.persist(livro);

			em.getTransaction().commit();

			TypedQuery<Livro> query = em.createQuery("SELECT l FROM Livro l", Livro.class);
			List<Livro> livros = query.getResultList();

			for (Livro item : livros) {
				System.out.println("Livro: " + item.getTitulo());
				System.out.println("Editora: " + item.getEditora().getNome());
				for (Autor autor : item.getAutores()) {
					System.out.println("Autor: " + autor.getNome());
				}
				System.out.println();
			}
		} finally {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			em.close();
			emf.close();
		}
	}
}
