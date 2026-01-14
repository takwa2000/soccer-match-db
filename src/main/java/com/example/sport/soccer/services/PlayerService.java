package com.example.sport.soccer.services;

import java.util.List;

import com.example.sport.soccer.models.Player;  // Assurez-vous d'utiliser le bon package

public interface PlayerService {
    public List<Player> getAllPlayers();  // Méthode pour récupérer tous les joueurs

    public Player updatePlayer(Player player);  // Méthode pour mettre à jour un joueur

    public void deletePlayer(Long id);  // Méthode pour supprimer un joueur

    public Player addPlayer(Player player);  // Méthode pour ajouter un joueur

    public Player findPlayerById(Long id);  // Méthode pour rechercher un joueur par ID
}
