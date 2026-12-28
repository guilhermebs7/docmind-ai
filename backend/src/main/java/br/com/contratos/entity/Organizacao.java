package br.com.contratos.entity;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
public class Organizacao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    @Column(name = "criada_em")
    private Instant criadaEm;

    protected Organizacao(){}

    public Organizacao(String nome) {
        this.nome = nome;
        this.criadaEm = Instant.now();
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
}

