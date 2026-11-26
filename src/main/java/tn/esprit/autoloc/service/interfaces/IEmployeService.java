package tn.esprit.autoloc.service.interfaces;

import tn.esprit.autoloc.domain.entities.Employe;

import java.util.Set;

public interface IEmployeService {
    public Set<Employe> retrieveAllEmploye();
    public Employe retrieveEmploye(Long employeId);
    public Employe addEmploye(Employe e);
    public void removeEmploye(Long employeId);
    public Employe modifyEmploye(Employe employe);

    public Employe desaffecterEmploye(Long idEmploye);
    public Employe affecterEmploye(Long idEmploye, Long idAgence);
}