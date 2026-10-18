package tn.esprit.autoloc.service.interfaces;

import tn.esprit.autoloc.domain.entities.Paiement;

import java.util.Set;

public interface IPaiementService {
    public Set<Paiement> retrieveAllPaiement();
    public Paiement retrievePaiement(Long paiementId);
    public Paiement addPaiement(Paiement p);
    public void removePaiement(Long paiementId);
    public Paiement modifyPaiement(Paiement paiement);
}