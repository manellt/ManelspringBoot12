package com.perf.cosmetique.Service;

import com.perf.cosmetique.Entitie.Produit;

import java.util.List;
import java.util.Optional;

public interface ProduitService {
    Produit ajouterProduit(Produit produit);
    Optional<Produit> afficherProduitById(Long id);

    List<Produit> afficherProduit();
}
