package com.mortalkombat.controller;

import com.mortalkombat.model.Fighter;
import com.mortalkombat.service.FighterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/characters") // Manter a mesma URL para compatibilidade com frontend
@CrossOrigin(origins = "*")
public class FighterController {

    @Autowired
    private FighterService fighterService;

    @GetMapping
    public ResponseEntity<List<Fighter>> getAllFighters() {
        List<Fighter> fighters = fighterService.getAllFighters();
        return ResponseEntity.ok(fighters);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Fighter> getFighterById(@PathVariable Long id) {
        return fighterService.getFighterById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<Fighter> getFighterByName(@PathVariable String name) {
        Fighter fighter = fighterService.getFighterByName(name);
        if (fighter != null) {
            return ResponseEntity.ok(fighter);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/faction/{faction}")
    public ResponseEntity<List<Fighter>> getFightersByFaction(@PathVariable String faction) {
        List<Fighter> fighters = fighterService.getFightersByFaction(faction);
        return ResponseEntity.ok(fighters);
    }

    @PostMapping
    public ResponseEntity<Fighter> createFighter(@RequestBody Fighter fighter) {
        Fighter createdFighter = fighterService.createFighter(fighter);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdFighter);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Fighter> updateFighter(@PathVariable Long id, @RequestBody Fighter fighter) {
        try {
            Fighter updatedFighter = fighterService.updateFighter(id, fighter);
            return ResponseEntity.ok(updatedFighter);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFighter(@PathVariable Long id) {
        try {
            fighterService.deleteFighter(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
