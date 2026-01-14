package com.example.sport.soccer.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PLAYER_ID")
    private Long id;

    @Column(name = "Name", nullable = false)
    private String name;

    @Column(name = "Number", nullable = false)
    private int nbr;

    @Column(name = "Poste", nullable = false)
    private String poste;

    // Constructeur par défaut
    public Player() {
        super();
    }

    // Constructeur avec paramètres
    public Player(Long id, String name, int nbr, String poste) {
        this.id = id;
        this.name = name;
        this.nbr = nbr;
        this.poste = poste;
    }

    // Getters et Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNbr() {
        return nbr;
    }

    public void setNbr(int nbr) {
        this.nbr = nbr;
    }

    public String getPoste() {
        return poste;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    @Override
    public String toString() {
        return "Player [id=" + id + ", name=" + name + ", nbr=" + nbr + ", poste=" + poste + "]";
    }
}
