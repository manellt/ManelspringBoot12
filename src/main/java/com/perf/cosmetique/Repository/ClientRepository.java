package com.perf.cosmetique.Repository;

import com.perf.cosmetique.Entitie.Client;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client,Long > {
    boolean existsByEmail(String email);


    Client findClientByEmail(String email);
}
