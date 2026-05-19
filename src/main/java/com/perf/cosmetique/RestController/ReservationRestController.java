package com.perf.cosmetique.RestController;

import com.perf.cosmetique.Entitie.Reservation;
import com.perf.cosmetique.Service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping(value = "/Reservation")
@CrossOrigin("*")
public class ReservationRestController {
    @Autowired
    ReservationService reservationService;
    @PostMapping("/client/{clientId}/produit/{produitId}")
    public ResponseEntity<Reservation>AjouterReservation(
            @PathVariable Long clientId,@PathVariable Long produitId,
            @RequestBody Reservation reservation
    )
    {
        Reservation created=reservationService.ajouterReservation(clientId,produitId,reservation);
        return ResponseEntity.ok(created);}


    @RequestMapping(method = RequestMethod.GET)
    public List<Reservation> afficherReservation(){
        return reservationService.afficherReservation();
    }

    public List<Reservation> getproduitByClient(Long id){
        return reservationService.getproduitByClient(id);
    }
    @RequestMapping("get-all-by-id-Client/{id}")
    public List<Reservation> listReservationByClient(@PathVariable Long id){
        return reservationService.getproduitByClient(id);
    }}