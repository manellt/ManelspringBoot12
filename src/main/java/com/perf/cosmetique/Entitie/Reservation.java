package com.perf.cosmetique.Entitie;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Reservation {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id ;
    @ManyToOne
    Client client;

    @ManyToOne
    Produit produit;

}
