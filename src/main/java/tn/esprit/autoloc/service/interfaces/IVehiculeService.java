package tn.esprit.autoloc.service.interfaces;

import tn.esprit.autoloc.domain.entities.Vehicule;

import tn.esprit.autoloc.domain.enums.CategorieVehicule;
import tn.esprit.autoloc.domain.enums.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

public interface IVehiculeService {
    public Set<Vehicule> retrieveAllVehicule();
    public Vehicule retrieveVehicule(Long vehiculeId);
    public Vehicule addVehicule(Vehicule v);
    public void removeVehicule(Long vehiculeId);
    public Vehicule modifyVehicule(Vehicule vehicule);

    public Vehicule affecterVehicule(Long idVehicule, Long idAgence);
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    // ===== Atelier Keywords =====
    List<Vehicule> getVehiculesByMarque(String marque);
    List<Vehicule> getVehiculesByCategorie(CategorieVehicule categorie);
    List<Vehicule> getVehiculesDisponibles();
    List<Vehicule> getVehiculesByMarqueContaining(String marque);
    List<Vehicule> getVehiculesByModeleStartingWith(String modele);
    List<Vehicule> getVehiculesTarifSuperieurA(BigDecimal tarif);
    List<Vehicule> getVehiculesTarifInferieurA(BigDecimal tarif);
    List<Vehicule> getVehiculesTarifSuperieurOuEgalA(BigDecimal tarif);
    List<Vehicule> getVehiculesDisponiblesByMarque(String marque);
    List<Vehicule> getVehiculesByDeuxCategories(CategorieVehicule c1, CategorieVehicule c2);
    List<Vehicule> getVehiculesByMarqueEtTarifInferieurA(String marque, BigDecimal tarif);
    List<Vehicule> getVehiculesDisponiblesTriesParTarifAsc();
    List<Vehicule> getVehiculesTriesParTarifDesc();
}