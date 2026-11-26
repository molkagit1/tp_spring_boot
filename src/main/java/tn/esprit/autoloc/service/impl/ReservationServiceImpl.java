package tn.esprit.autoloc.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.entities.Reservation;
import tn.esprit.autoloc.repository.ReservationRepository;
import tn.esprit.autoloc.service.interfaces.IReservationService;

import java.util.HashSet;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private final ReservationRepository reservationRepository;

    @Override
    public Set<Reservation> retrieveAllReservation() {
        return new HashSet<>(reservationRepository.findAll());
    }

    @Override
    public Reservation retrieveReservation(Long reservationId) {
        return reservationRepository.findById(reservationId).orElse(null);
    }

    @Override
    public Reservation addReservation(Reservation r) {
        return reservationRepository.save(r);
    }

    @Override
    public void removeReservation(Long reservationId) {
        reservationRepository.deleteById(reservationId);
    }

    @Override
    public Reservation modifyReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    // ===================== Atelier Keywords =====================

    @Override
    public List<Reservation> getReservationsDebutApres(LocalDate date) {
        return reservationRepository.findByDateDebutAfter(date);
    }

    @Override
    public List<Reservation> getReservationsFinAvant(LocalDate date) {
        return reservationRepository.findByDateFinBefore(date);
    }
}