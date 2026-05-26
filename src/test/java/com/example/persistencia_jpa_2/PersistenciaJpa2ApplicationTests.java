package com.example.persistencia_jpa_2;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.example.persistencia_jpa_2.entidades.Livro;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@SpringBootTest
class PersistenciaJpa2ApplicationTests {

	@Autowired
	private EntityManager entityManager;


	@Test
	@Transactional
	@Rollback(false)
	public void deveInserirUmLivro(){
		
		Livro l1 = new Livro();
		l1.setTitulo("Clean Code");
		l1.setAutor("Robert C. Martin");
		l1.setIsbn("123");
		l1.setDisponivel(true);

		entityManager.persist(l1);

		System.out.println("O id do objeto inserido foi:" + l1.getId());



		entityManager.flush();


		Assertions.assertThat(l1.)

	}
}
