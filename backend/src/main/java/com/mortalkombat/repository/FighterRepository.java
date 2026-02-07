package com.mortalkombat.repository;

import com.mortalkombat.model.Fighter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FighterRepository extends JpaRepository<Fighter, Long> {

    // Custom query methods
    Fighter findByName(String name);

    List<Fighter> findByFaction(String faction);
}
