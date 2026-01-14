package com.example.sport.soccer.repositories;

import com.example.sport.soccer.models.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {
    // Tu peux ajouter des méthodes personnalisées ici si nécessaire
    // Par exemple, trouver une équipe par son nom :
    // Team findByName(String name);
}
