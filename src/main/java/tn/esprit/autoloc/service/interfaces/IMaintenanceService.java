package tn.esprit.autoloc.service.interfaces;

import tn.esprit.autoloc.domain.entities.Maintenance;

import java.util.Set;

public interface IMaintenanceService {
    public Set<Maintenance> retrieveAllMaintenance();
    public Maintenance retrieveMaintenance(Long maintenanceId);
    public Maintenance addMaintenance(Maintenance m);
    public void removeMaintenance(Long maintenanceId);
    public Maintenance modifyMaintenance(Maintenance maintenance);
}