package tn.esprit.autoloc.service.interfaces;

import tn.esprit.autoloc.domain.entities.Equipement;

import java.util.Set;

public interface IEquipementService {
    public Set<Equipement> retrieveAllEquipement();
    public Equipement retrieveEquipement(Long equipementId);
    public Equipement addEquipement(Equipement e);
    public void removeEquipement(Long equipementId);
    public Equipement modifyEquipement(Equipement equipement);
}