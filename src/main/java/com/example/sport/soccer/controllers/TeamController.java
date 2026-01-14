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

import com.example.sport.soccer.models.Team;
import com.example.sport.soccer.services.TeamService;

@CrossOrigin("*") // Permet d'autoriser les requêtes de tous les domaines
@RestController // Spécifie que cette classe est un contrôleur REST
@RequestMapping("/api/teams") // URL de base pour les endpoints relatifs aux équipes
public class TeamController {

    // Injection de la dépendance du service TeamService
    @Autowired
    private TeamService teamService;

    // GET request pour récupérer toutes les équipes
    @GetMapping("")
    public List<Team> getAllTeams() {
        return teamService.getAllTeams(); // Appelle la méthode du service pour récupérer toutes les équipes
    }

    // GET request pour récupérer une équipe spécifique par son ID
    @GetMapping("/{id}")
    public Team getTeam(@PathVariable Long id) {
        return teamService.findTeamById(id); // Récupère une équipe par son ID via le service
    }

    // POST request pour ajouter une nouvelle équipe
    @PostMapping("")
    public Team addTeam(@RequestBody Team team) {
        return teamService.addTeam(team); // Appelle le service pour ajouter une nouvelle équipe
    }

    // PUT request pour mettre à jour une équipe existante
    @PutMapping("/{id}")
    public Team updateTeam(@PathVariable Long id, @RequestBody Team team) {
        team.setId(id); // Met à jour l'ID de l'équipe
        return teamService.updateTeam(team); // Appelle le service pour mettre à jour l'équipe
    }

    // DELETE request pour supprimer une équipe par son ID
    @DeleteMapping("/{id}")
    public void deleteTeam(@PathVariable Long id) {
        teamService.deleteTeam(id); // Appelle le service pour supprimer l'équipe par son ID
    }
}
