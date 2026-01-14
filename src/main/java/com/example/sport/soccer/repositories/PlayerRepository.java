package com.example.sport.soccer.repositories;

import com.example.sport.soccer.models.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {
    // Tu peux ajouter des méthodes personnalisées si nécessaire, par exemple :
    // List<Player> findByPoste(String poste);
}
