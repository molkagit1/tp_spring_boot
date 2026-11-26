package tn.esprit.autoloc.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.entities.Agence;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.service.interfaces.IAgenceService;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgenceService {

    private final AgenceRepository agenceRepository;

    @Override
    public Set<Agence> retrieveAllAgence() {
        return new HashSet<>(agenceRepository.findAll());
    }

    @Override
    public Agence retrieveAgence(Long agenceId) {
        return agenceRepository.findById(agenceId).orElse(null);
    }

    @Override
    public Agence addAgence(Agence a) {
        return agenceRepository.save(a);
    }

    @Override
    public void removeAgence(Long agenceId) {
        agenceRepository.deleteById(agenceId);
    }

    @Override
    public Agence modifyAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    // ===================== Atelier Keywords =====================

    @Override
    public List<Agence> getAgencesByVille(String ville) {
        return agenceRepository.findByVille(ville);
    }

    @Override
    public List<Agence> getAgencesByNomEndingWith(String suffixe) {
        return agenceRepository.findByNomEndingWith(suffixe);
    }
}