package tn.esprit.autoloc.web.controller;

import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.domain.entities.Reservation;
import tn.esprit.autoloc.service.interfaces.IReservationService;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationRestController {

    private IReservationService reservationService;

    // http://localhost:8089/autoloc/reservation/retrieve-all-reservations
    @GetMapping("/retrieve-all-reservations")
    public Set<Reservation> getReservations() {
        return reservationService.retrieveAllReservation();
    }

    // http://localhost:8089/autoloc/reservation/retrieve-reservation/8
    @GetMapping("/retrieve-reservation/{reservation-id}")
    public Reservation retrieveReservation(@PathVariable("reservation-id") Long reservationId) {
        return reservationService.retrieveReservation(reservationId);
    }

    // http://localhost:8089/autoloc/reservation/add-reservation
    @PostMapping("/add-reservation")
    public Reservation addReservation(@RequestBody Reservation r) {
        return reservationService.addReservation(r);
    }

    // http://localhost:8089/autoloc/reservation/remove-reservation/8
    @DeleteMapping("/remove-reservation/{reservation-id}")
    public void removeReservation(@PathVariable("reservation-id") Long reservationId) {
        reservationService.removeReservation(reservationId);
    }

    // http://localhost:8089/autoloc/reservation/modify-reservation
    @PutMapping("/modify-reservation")
    public Reservation modifyReservation(@RequestBody Reservation reservation) {
        return reservationService.modifyReservation(reservation);
    }

    // ===================== Atelier Keywords =====================

    // 14. http://localhost:8089/autoloc/reservation/debut-apres?date=2026-01-01
    @GetMapping("/debut-apres")
    public List<Reservation> getDebutApres(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.getReservationsDebutApres(date);
    }

    // 15. http://localhost:8089/autoloc/reservation/fin-avant?date=2026-12-31
    @GetMapping("/fin-avant")
    public List<Reservation> getFinAvant(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.getReservationsFinAvant(date);
    }
}