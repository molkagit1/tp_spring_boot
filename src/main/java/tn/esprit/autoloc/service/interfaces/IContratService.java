package tn.esprit.autoloc.service.interfaces;

import tn.esprit.autoloc.domain.entities.Contrat;

import java.util.Set;

public interface IContratService {
    public Set<Contrat> retrieveAllContrat();
    public Contrat retrieveContrat(Long contratId);
    public Contrat addContrat(Contrat c);
    public void removeContrat(Long contratId);
    public Contrat modifyContrat(Contrat contrat);
}