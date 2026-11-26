package tn.esprit.autoloc.web.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.entities.Employe;
import tn.esprit.autoloc.service.interfaces.IEmployeService;

import java.util.Set;

@RestController
@AllArgsConstructor
@RequestMapping("/employe")
public class EmployeRestController {

    private IEmployeService employeService;

    // http://localhost:8089/autoloc/employe/retrieve-all-employes
    @GetMapping("/retrieve-all-employes")
    public Set<Employe> getEmployes() {
        return employeService.retrieveAllEmploye();
    }

    // http://localhost:8089/autoloc/employe/retrieve-employe/8
    @GetMapping("/retrieve-employe/{employe-id}")
    public Employe retrieveEmploye(@PathVariable("employe-id") Long employeId) {
        return employeService.retrieveEmploye(employeId);
    }

    // http://localhost:8089/autoloc/employe/add-employe
    @PostMapping("/add-employe")
    public Employe addEmploye(@RequestBody Employe e) {
        return employeService.addEmploye(e);
    }

    // http://localhost:8089/autoloc/employe/remove-employe/8
    @DeleteMapping("/remove-employe/{employe-id}")
    public void removeEmploye(@PathVariable("employe-id") Long employeId) {
        employeService.removeEmploye(employeId);
    }

    // http://localhost:8089/autoloc/employe/modify-employe
    @PutMapping("/modify-employe")
    public Employe modifyEmploye(@RequestBody Employe employe) {
        return employeService.modifyEmploye(employe);
    }

    // http://localhost:8089/autoloc/employe/desaffecter-employe/1
    @PutMapping("/desaffecter-employe/{employe-id}")
    public Employe desaffecterEmploye(@PathVariable("employe-id") Long employeId) {
        return employeService.desaffecterEmploye(employeId);
    }

    // http://localhost:8089/autoloc/employe/affecter-employe/1/2
    @PutMapping("/affecter-employe/{employe-id}/{agence-id}")
    public Employe affecterEmploye(@PathVariable("employe-id") Long employeId,
                                   @PathVariable("agence-id") Long agenceId) {
        return employeService.affecterEmploye(employeId, agenceId);
    }
}