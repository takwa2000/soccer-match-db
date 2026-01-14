package com.example.sport.soccer.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.sport.soccer.models.Player;  // Assurez-vous d'utiliser le bon package
import com.example.sport.soccer.repositories.PlayerRepository;  // Assurez-vous d'utiliser le bon package

@Service
public class PlayerServiceImpl implements PlayerService {

    @Autowired
    private PlayerRepository playerRepository;  // Injection du repository

    @Override
    public List<Player> getAllPlayers() {
        return playerRepository.findAll();  // Récupère tous les joueurs
    }

    @Override
    public Player updatePlayer(Player player) {
        return playerRepository.save(player);  // Met à jour un joueur
    }

    @Override
    public void deletePlayer(Long id) {
        playerRepository.deleteById(id);  // Supprime un joueur par ID
    }

    @Override
    public Player addPlayer(Player player) {
        return playerRepository.save(player);  // Ajoute un nouveau joueur
    }

    @Override
    public Player findPlayerById(Long id) {
        return playerRepository.findById(id).orElse(null);  // Recherche un joueur par ID
    }
}
