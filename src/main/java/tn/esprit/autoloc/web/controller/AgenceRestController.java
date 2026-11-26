package tn.esprit.autoloc.web.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.entities.Agence;
import tn.esprit.autoloc.service.interfaces.IAgenceService;

import java.util.List;
import java.util.Set;

@RestController
@AllArgsConstructor
@RequestMapping("/agence")
public class AgenceRestController {

    private IAgenceService agenceService;

    // http://localhost:8089/autoloc/agence/retrieve-all-agences
    @GetMapping("/retrieve-all-agences")
    public Set<Agence> getAgences() {
        return agenceService.retrieveAllAgence();
    }

    // http://localhost:8089/autoloc/agence/retrieve-agence/8
    @GetMapping("/retrieve-agence/{agence-id}")
    public Agence retrieveAgence(@PathVariable("agence-id") Long agenceId) {
        return agenceService.retrieveAgence(agenceId);
    }

    // http://localhost:8089/autoloc/agence/add-agence
    @PostMapping("/add-agence")
    public Agence addAgence(@RequestBody Agence a) {
        return agenceService.addAgence(a);
    }

    // http://localhost:8089/autoloc/agence/remove-agence/8
    @DeleteMapping("/remove-agence/{agence-id}")
    public void removeAgence(@PathVariable("agence-id") Long agenceId) {
        agenceService.removeAgence(agenceId);
    }

    // http://localhost:8089/autoloc/agence/modify-agence
    @PutMapping("/modify-agence")
    public Agence modifyAgence(@RequestBody Agence agence) {
        return agenceService.modifyAgence(agence);
    }

    // ===================== Atelier Keywords =====================

    // 4. http://localhost:8089/autoloc/agence/by-ville/Tunis
    @GetMapping("/by-ville/{ville}")
    public List<Agence> getByVille(@PathVariable String ville) {
        return agenceService.getAgencesByVille(ville);
    }

    // 7. http://localhost:8089/autoloc/agence/nom-termine?valeur=Centre
    @GetMapping("/nom-termine")
    public List<Agence> getByNomEndingWith(@RequestParam String valeur) {
        return agenceService.getAgencesByNomEndingWith(valeur);
    }
}