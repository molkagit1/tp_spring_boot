package tn.esprit.autoloc.service.interfaces;

import tn.esprit.autoloc.domain.entities.Reservation;

import java.util.Set;

public interface IReservationService {
    public Set<Reservation> retrieveAllReservation();
    public Reservation retrieveReservation(Long reservationId);
    public Reservation addReservation(Reservation r);
    public void removeReservation(Long reservationId);
    public Reservation modifyReservation(Reservation reservation);
}