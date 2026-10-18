package tn.esprit.autoloc.service.interfaces;

import tn.esprit.autoloc.domain.entities.Client;

import java.util.Set;

public interface IClientService {
    public Set<Client> retrieveAllClient();
    public Client retrieveClient(Long clientId);
    public Client addClient(Client c);
    public void removeClient(Long clientId);
    public Client modifyClient(Client client);
}