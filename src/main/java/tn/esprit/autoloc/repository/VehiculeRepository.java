package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.domain.entities.Vehicule;
import tn.esprit.autoloc.domain.enums.CategorieVehicule;
import tn.esprit.autoloc.domain.enums.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // ===== Partie I – Recherches simples =====

    List<Vehicule> findByMarque(String marque);


    List<Vehicule> findByCategorie(CategorieVehicule categorie);


    List<Vehicule> findByStatut(StatutVehicule statut);

    // ===== Partie II – Recherches partielles =====

    List<Vehicule> findByMarqueContaining(String marque);


    List<Vehicule> findByModeleStartingWith(String modele);

    // ===== Partie III – Comparaisons numériques =====

    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);


    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);


    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);

    // ===== Partie IV – Combinaison de critères =====

    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);


    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule c1, CategorieVehicule c2);


    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif);

    // ===== Partie VI – Tri =====

    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);


    List<Vehicule> findAllByOrderByTarifJournalierDesc();
}