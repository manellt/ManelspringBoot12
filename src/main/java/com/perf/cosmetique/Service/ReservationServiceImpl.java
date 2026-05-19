package com.perf.cosmetique.Service;

import com.perf.cosmetique.Entitie.Client;
import com.perf.cosmetique.Entitie.Produit;
import com.perf.cosmetique.Entitie.Reservation;
import com.perf.cosmetique.Repository.ClientRepository;
import com.perf.cosmetique.Repository.ProduitRepository;
import com.perf.cosmetique.Repository.ReservationRepository;
import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ReservationServiceImpl implements ReservationService {
    @Autowired
    ReservationRepository reservationRepository;
    @Autowired
    ClientRepository clientRepository;
    @Autowired
    ProduitRepository produitRepository;
    @Override
    public List<Reservation> afficherReservation() {
        return reservationRepository.findAll();
    }

    @Override
    public List<Reservation>getproduitByClient(Long id) {
        return reservationRepository.findByClientId(id);
    }

    @Override
    public Reservation ajouterReservation(Long clientId, Long produitId, Reservation reservation) {
        Client client = clientRepository.findById(clientId).orElseThrow(() -> new RuntimeException("client not found"));
        Produit produit = produitRepository.findById(produitId).orElseThrow(() -> new RuntimeException("Produit not found"));
        reservation.setClient(client);
        reservation.setProduit(produit);
        return reservationRepository.save(reservation);
    }


}
