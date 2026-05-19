package com.perf.cosmetique.Service;

import com.perf.cosmetique.Entitie.Produit;
import com.perf.cosmetique.Repository.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class ProduitServiceImpl implements ProduitService {
    @Autowired
    ProduitRepository produitRepository;



    @Override
    public Produit ajouterProduit(Produit produit) {
        return produitRepository.save(produit);
    }


    @Override
    public Optional afficherProduitById(Long id) {
        return produitRepository.findById( id);
    }

    @Override
    public List<Produit> afficherProduit() {
        return produitRepository.findAll();
    }
}