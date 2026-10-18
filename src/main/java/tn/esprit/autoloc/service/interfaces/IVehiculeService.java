package tn.esprit.autoloc.service.interfaces;

import tn.esprit.autoloc.domain.entities.Vehicule;

import java.util.Set;

public interface IVehiculeService {
    public Set<Vehicule> retrieveAllVehicule();
    public Vehicule retrieveVehicule(Long vehiculeId);
    public Vehicule addVehicule(Vehicule v);
    public void removeVehicule(Long vehiculeId);
    public Vehicule modifyVehicule(Vehicule vehicule);
}