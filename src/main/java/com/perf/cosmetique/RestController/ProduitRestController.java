package com.perf.cosmetique.RestController;
import com.perf.cosmetique.Entitie.Produit;
import com.perf.cosmetique.Service.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@RestController
@RequestMapping(value = "/Produit")
@CrossOrigin("*")

public class ProduitRestController {
    @Autowired
    ProduitService produitService;
    @RequestMapping(method = RequestMethod.POST)
    public Produit ajouterProduit(@RequestBody Produit produit){
        return produitService.ajouterProduit(produit);

    }
    @RequestMapping(method = RequestMethod.GET)
    public List<Produit> afficherProduit(){
        return produitService.afficherProduit();
    }
    @RequestMapping(method = RequestMethod.GET,value = "/{id}")
    public Optional<Produit> afficheProduitById(@PathVariable("id") Long id)
    {
        return produitService.afficherProduitById(id);
    }
}
