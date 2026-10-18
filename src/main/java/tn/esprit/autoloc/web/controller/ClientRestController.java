package tn.esprit.autoloc.web.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.entities.Client;
import tn.esprit.autoloc.service.interfaces.IClientService;

import java.util.Set;

@RestController
@AllArgsConstructor
@RequestMapping("/client")
public class ClientRestController {

    private IClientService clientService;

    // http://localhost:8089/autoloc/client/retrieve-all-clients
    @GetMapping("/retrieve-all-clients")
    public Set<Client> getClients() {
        return clientService.retrieveAllClient();
    }

    // http://localhost:8089/autoloc/client/retrieve-client/8
    @GetMapping("/retrieve-client/{client-id}")
    public Client retrieveClient(@PathVariable("client-id") Long clientId) {
        return clientService.retrieveClient(clientId);
    }

    // http://localhost:8089/autoloc/client/add-client
    @PostMapping("/add-client")
    public Client addClient(@RequestBody Client c) {
        return clientService.addClient(c);
    }

    // http://localhost:8089/autoloc/client/remove-client/8
    @DeleteMapping("/remove-client/{client-id}")
    public void removeClient(@PathVariable("client-id") Long clientId) {
        clientService.removeClient(clientId);
    }

    // http://localhost:8089/autoloc/client/modify-client
    @PutMapping("/modify-client")
    public Client modifyClient(@RequestBody Client client) {
        return clientService.modifyClient(client);
    }
}