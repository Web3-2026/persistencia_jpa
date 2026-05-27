package com.example.persistencia_jpa_2.repositorios;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.persistencia_jpa_2.entidades.Livro;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {

    @Query(value = "SELECT * FROM livro WHERE titulo = :titulo", nativeQuery = true)
    public List<Livro> buscarPorTitulo(@Param("titulo") String titulo);

}
