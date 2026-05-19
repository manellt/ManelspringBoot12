package com.perf.cosmetique.Service;
import com.perf.cosmetique.Entitie.Client;

import java.util.List;
import java.util.Optional;

public interface ClientService {
    Client ajouterClient(Client client);
    Client modifierClient(Client client);
    void supprimerClient(Long id);
    Optional<Client> afficherClientById(Long id);
    List<Client> affichierClient();
}
