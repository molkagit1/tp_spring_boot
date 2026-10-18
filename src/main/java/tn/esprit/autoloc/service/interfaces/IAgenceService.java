package tn.esprit.autoloc.service.interfaces;

import tn.esprit.autoloc.domain.entities.Agence;

import java.util.Set;

public interface IAgenceService {
    public Set<Agence> retrieveAllAgence();
    public Agence retrieveAgence(Long agenceId);
    public Agence addAgence(Agence a);
    public void removeAgence(Long agenceId);
    public Agence modifyAgence(Agence agence);
}