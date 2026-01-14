package com.example.sport.soccer.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.sport.soccer.models.Player;
import com.example.sport.soccer.services.PlayerService;

@CrossOrigin("*") // Permet d'autoriser les requêtes de tous les domaines
@RestController // Spécifie que cette classe est un contrôleur REST
@RequestMapping("/api/players") // URL de base pour les endpoints relatifs aux joueurs
public class PlayerController {

    // Injection du service PlayerService
    @Autowired
    private PlayerService playerService;

    // GET request pour récupérer tous les joueurs
    @GetMapping("")
    public List<Player> getAllPlayers() {
        return playerService.getAllPlayers(); // Appelle la méthode du service pour récupérer tous les joueurs
    }

    // GET request pour récupérer un joueur spécifique par son ID
    @GetMapping("/{id}")
    public Player getPlayer(@PathVariable Long id) {
        return playerService.findPlayerById(id); // Récupère un joueur par son ID via le service
    }

    // POST request pour ajouter un nouveau joueur
    @PostMapping("")
    public Player addPlayer(@RequestBody Player player) {
        return playerService.addPlayer(player); // Appelle le service pour ajouter un nouveau joueur
    }

    // PUT request pour mettre à jour un joueur existant
    @PutMapping("/{id}")
    public Player updatePlayer(@PathVariable Long id, @RequestBody Player player) {
        player.setId(id); // Met à jour l'ID du joueur
        return playerService.updatePlayer(player); // Appelle le service pour mettre à jour le joueur
    }

    // DELETE request pour supprimer un joueur par son ID
    @DeleteMapping("/{id}")
    public void deletePlayer(@PathVariable Long id) {
        playerService.deletePlayer(id); // Appelle le service pour supprimer le joueur par son ID
    }
}
