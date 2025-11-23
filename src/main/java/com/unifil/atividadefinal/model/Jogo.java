package com.unifil.atividadefinal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "jogos")
public class Jogo {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String titulo;
    private String descricao;
    private double preco;

    @OneToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "id_desenvolvedor")
    private Desenvolvedor desenvolvedor;

}
