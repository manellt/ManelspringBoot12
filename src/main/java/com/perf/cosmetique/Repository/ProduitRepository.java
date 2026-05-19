package com.perf.cosmetique.Repository;
import com.perf.cosmetique.Entitie.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepository extends JpaRepository<Produit,Long> {

}