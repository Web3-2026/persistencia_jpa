package com.example.persistencia_jpa_2;

import java.util.Arrays;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.example.persistencia_jpa_2.entidades.Livro;
import com.example.persistencia_jpa_2.enumeracoes.StatusLivro;
import com.example.persistencia_jpa_2.repositorios.LivroRepository;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@SpringBootTest
class PersistenciaJpa2ApplicationTests {

	@Autowired
	private EntityManager entityManager;

	@Autowired
	LivroRepository livroRepository;


	@Test
	@Transactional
	@Rollback(false)
	public void deveInserirUmLivro(){
		
		Livro l1 = new Livro();
		l1.setTitulo("Clean Code");
		l1.setAutor("Robert C. Martin");
		l1.setIsbn("9786587380964");
		l1.setDisponivel(true);
		l1.setStatus(StatusLivro.EM_BOM_ESTADO);
		l1.setPalavrasChave(Arrays.asList("bom", "técnico", "informática"));

		entityManager.persist(l1);

		//Objeto monitorado

		System.out.println("O id do objeto inserido foi:" + l1.getId());


		entityManager.flush();

		Assertions.assertThat(l1.getId()).isNotNull();

	}

	@Test
	@Transactional
	@Rollback(false)
	public void deveBuscarUmLivroPeloSeuId(){

		Livro l1 = entityManager.find(Livro.class, 4);

		//System.out.println(l1);

		Assertions.assertThat(l1).isNotNull();
		Assertions.assertThat(l1.getTitulo()).isEqualTo("Clean Code");

		//l1.setTitulo("Outro título de livro");

		entityManager.flush();

	}

	@Test
	@Transactional
	public void deveRemoverUmLivro(){

		Livro l1 = entityManager.find(Livro.class, 4);

		entityManager.remove(l1);

	}


	@Test
	public void deveInserirUmLivroUsandoRepository(){

		livroRepository.


	}


}
