package com.mortalkombat.service;

import com.mortalkombat.model.Fighter;
import com.mortalkombat.repository.FighterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FighterService {

    @Autowired
    private FighterRepository fighterRepository;

    public List<Fighter> getAllFighters() {
        return fighterRepository.findAll();
    }

    public Optional<Fighter> getFighterById(Long id) {
        return fighterRepository.findById(id);
    }

    public Fighter getFighterByName(String name) {
        return fighterRepository.findByName(name);
    }

    public List<Fighter> getFightersByFaction(String faction) {
        return fighterRepository.findByFaction(faction);
    }

    public Fighter createFighter(Fighter fighter) {
        return fighterRepository.save(fighter);
    }

    public Fighter updateFighter(Long id, Fighter fighterDetails) {
        Fighter fighter = fighterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fighter not found with id: " + id));

        fighter.setName(fighterDetails.getName());
        fighter.setTitle(fighterDetails.getTitle());
        fighter.setImageUrl(fighterDetails.getImageUrl());
        fighter.setHealth(fighterDetails.getHealth());
        fighter.setAttack(fighterDetails.getAttack());
        fighter.setDefense(fighterDetails.getDefense());
        fighter.setSpeed(fighterDetails.getSpeed());
        fighter.setSpecialMove(fighterDetails.getSpecialMove());
        fighter.setFaction(fighterDetails.getFaction());
        fighter.setVariant(fighterDetails.getVariant());
        fighter.setDescription(fighterDetails.getDescription());

        return fighterRepository.save(fighter);
    }

    public void deleteFighter(Long id) {
        Fighter fighter = fighterRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fighter not found with id: " + id));
        fighterRepository.delete(fighter);
    }
}
