package com.perf.cosmetique.Service;

import com.perf.cosmetique.Entitie.Reservation;

import java.util.List;

public interface ReservationService {
    Reservation ajouterReservation(Long clientId, Long produitId, Reservation reservation);

    List<Reservation> afficherReservation();

    List<Reservation> getproduitByClient(Long id);
}
