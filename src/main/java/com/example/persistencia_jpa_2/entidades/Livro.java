package com.example.persistencia_jpa_2.entidades;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.example.persistencia_jpa_2.enumeracoes.StatusLivro;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Table(name = "tb_livros")
@Data
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titulo", nullable = false, length = 240)
    private String titulo;

    @NotEmpty
    private String autor;

    @Size(min = 10, max = 13)
    @Column(unique = true)
    private String isbn;

    private boolean disponivel = true;

    @Enumerated(EnumType.STRING)
    private StatusLivro status;

    @ElementCollection
    private List<String> palavrasChave = new ArrayList<>();

    @CreationTimestamp
    private LocalDateTime dataCadastro;

    @UpdateTimestamp
    private LocalDateTime ultimaAtualizacao;

    private Integer quantidadeDisponivel;

    @Version
    private Long versao;

}
