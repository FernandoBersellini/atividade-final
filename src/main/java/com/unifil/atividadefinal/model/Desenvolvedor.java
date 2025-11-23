package com.unifil.atividadefinal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "desenvolvedores")
public class Desenvolvedor {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String nome;
    private String email;
}
