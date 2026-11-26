package tn.esprit.autoloc.service.interfaces;

import tn.esprit.autoloc.domain.entities.Maintenance;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public interface IMaintenanceService {
    public Set<Maintenance> retrieveAllMaintenance();
    public Maintenance retrieveMaintenance(Long maintenanceId);
    public Maintenance addMaintenance(Maintenance m);
    public void removeMaintenance(Long maintenanceId);
    public Maintenance modifyMaintenance(Maintenance maintenance);

    // ===== Atelier Keywords =====
    List<Maintenance> getMaintenancesFinEntre(LocalDate d1, LocalDate d2);
}