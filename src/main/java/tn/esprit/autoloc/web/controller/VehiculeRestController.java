package tn.esprit.autoloc.web.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.entities.Vehicule;
import tn.esprit.autoloc.service.interfaces.IVehiculeService;

import tn.esprit.autoloc.domain.enums.CategorieVehicule;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
public class VehiculeRestController {

    private IVehiculeService vehiculeService;

    // http://localhost:8089/autoloc/vehicule/retrieve-all-vehicules
    @GetMapping("/retrieve-all-vehicules")
    public Set<Vehicule> getVehicules() {
        return vehiculeService.retrieveAllVehicule();
    }

    // http://localhost:8089/autoloc/vehicule/retrieve-vehicule/8
    @GetMapping("/retrieve-vehicule/{vehicule-id}")
    public Vehicule retrieveVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        return vehiculeService.retrieveVehicule(vehiculeId);
    }

    // http://localhost:8089/autoloc/vehicule/add-vehicule
    @PostMapping("/add-vehicule")
    public Vehicule addVehicule(@RequestBody Vehicule v) {
        return vehiculeService.addVehicule(v);
    }

    // http://localhost:8089/autoloc/vehicule/remove-vehicule/8
    @DeleteMapping("/remove-vehicule/{vehicule-id}")
    public void removeVehicule(@PathVariable("vehicule-id") Long vehiculeId) {
        vehiculeService.removeVehicule(vehiculeId);
    }

    // http://localhost:8089/autoloc/vehicule/modify-vehicule
    @PutMapping("/modify-vehicule")
    public Vehicule modifyVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifyVehicule(vehicule);
    }

    // http://localhost:8089/autoloc/vehicule/affecter-vehicule/1/2
    @PutMapping("/affecter-vehicule/{vehicule-id}/{agence-id}")
    public Vehicule affecterVehicule(@PathVariable("vehicule-id") Long vehiculeId,
                                     @PathVariable("agence-id") Long agenceId) {
        return vehiculeService.affecterVehicule(vehiculeId, agenceId);
    }

    // http://localhost:8089/autoloc/vehicule/affecter-equipement/1/3
    @PutMapping("/affecter-equipement/{vehicule-id}/{equipement-id}")
    public Vehicule affecterEquipement(@PathVariable("vehicule-id") Long vehiculeId,
                                       @PathVariable("equipement-id") Long equipementId) {
        return vehiculeService.affecterEquipement(vehiculeId, equipementId);
    }

    // http://localhost:8089/autoloc/vehicule/desaffecter-equipement/1/3
    @PutMapping("/desaffecter-equipement/{vehicule-id}/{equipement-id}")
    public Vehicule desaffecterEquipement(@PathVariable("vehicule-id") Long vehiculeId,
                                          @PathVariable("equipement-id") Long equipementId) {
        return vehiculeService.desaffecterEquipement(vehiculeId, equipementId);
    }

    // ===================== Atelier Keywords =====================

    // 1. http://localhost:8089/autoloc/vehicule/by-marque/Peugeot
    @GetMapping("/by-marque/{marque}")
    public List<Vehicule> getByMarque(@PathVariable String marque) {
        return vehiculeService.getVehiculesByMarque(marque);
    }

    // 2. http://localhost:8089/autoloc/vehicule/by-categorie/SUV
    @GetMapping("/by-categorie/{categorie}")
    public List<Vehicule> getByCategorie(@PathVariable CategorieVehicule categorie) {
        return vehiculeService.getVehiculesByCategorie(categorie);
    }

    // 3. http://localhost:8089/autoloc/vehicule/disponibles
    @GetMapping("/disponibles")
    public List<Vehicule> getDisponibles() {
        return vehiculeService.getVehiculesDisponibles();
    }

    // 5. http://localhost:8089/autoloc/vehicule/marque-contient?valeur=eug
    @GetMapping("/marque-contient")
    public List<Vehicule> getByMarqueContaining(@RequestParam String valeur) {
        return vehiculeService.getVehiculesByMarqueContaining(valeur);
    }

    // 6. http://localhost:8089/autoloc/vehicule/modele-commence?valeur=20
    @GetMapping("/modele-commence")
    public List<Vehicule> getByModeleStartingWith(@RequestParam String valeur) {
        return vehiculeService.getVehiculesByModeleStartingWith(valeur);
    }

    // 8. http://localhost:8089/autoloc/vehicule/tarif-superieur?tarif=100
    @GetMapping("/tarif-superieur")
    public List<Vehicule> getTarifSuperieur(@RequestParam(defaultValue = "100") BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifSuperieurA(tarif);
    }

    // 9. http://localhost:8089/autoloc/vehicule/tarif-inferieur?tarif=50
    @GetMapping("/tarif-inferieur")
    public List<Vehicule> getTarifInferieur(@RequestParam(defaultValue = "50") BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifInferieurA(tarif);
    }

    // 10. http://localhost:8089/autoloc/vehicule/tarif-superieur-egal?tarif=80
    @GetMapping("/tarif-superieur-egal")
    public List<Vehicule> getTarifSuperieurOuEgal(@RequestParam(defaultValue = "80") BigDecimal tarif) {
        return vehiculeService.getVehiculesTarifSuperieurOuEgalA(tarif);
    }

    // 11. http://localhost:8089/autoloc/vehicule/disponibles/by-marque/Peugeot
    @GetMapping("/disponibles/by-marque/{marque}")
    public List<Vehicule> getDisponiblesByMarque(@PathVariable String marque) {
        return vehiculeService.getVehiculesDisponiblesByMarque(marque);
    }

    // 12. http://localhost:8089/autoloc/vehicule/by-categories?c1=SUV&c2=BERLINE
    @GetMapping("/by-categories")
    public List<Vehicule> getByDeuxCategories(@RequestParam(defaultValue = "SUV") CategorieVehicule c1,
                                              @RequestParam(defaultValue = "BERLINE") CategorieVehicule c2) {
        return vehiculeService.getVehiculesByDeuxCategories(c1, c2);
    }

    // 13. http://localhost:8089/autoloc/vehicule/by-marque-tarif-inferieur?marque=Peugeot&tarif=100
    @GetMapping("/by-marque-tarif-inferieur")
    public List<Vehicule> getByMarqueEtTarifInferieur(@RequestParam String marque,
                                                      @RequestParam(defaultValue = "100") BigDecimal tarif) {
        return vehiculeService.getVehiculesByMarqueEtTarifInferieurA(marque, tarif);
    }

    // 17. http://localhost:8089/autoloc/vehicule/disponibles/tri-tarif-asc
    @GetMapping("/disponibles/tri-tarif-asc")
    public List<Vehicule> getDisponiblesTriesAsc() {
        return vehiculeService.getVehiculesDisponiblesTriesParTarifAsc();
    }

    // 18. http://localhost:8089/autoloc/vehicule/tri-tarif-desc
    @GetMapping("/tri-tarif-desc")
    public List<Vehicule> getTriesDesc() {
        return vehiculeService.getVehiculesTriesParTarifDesc();
    }
}