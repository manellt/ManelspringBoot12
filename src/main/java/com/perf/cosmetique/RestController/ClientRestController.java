package com.perf.cosmetique.RestController;
import com.perf.cosmetique.Entitie.Client;
import com.perf.cosmetique.Repository.ClientRepository;
import com.perf.cosmetique.Service.ClientService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.support.ManagedMap;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
@RestController
@RequestMapping(value = "/Client")
@CrossOrigin("*")
public class ClientRestController {
    @Autowired
    ClientService clientService;
    BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
    @Autowired
    ClientRepository clientRepository;

    @RequestMapping(method = RequestMethod.POST)
    ResponseEntity<?> ajouterClient(@RequestBody Client client) {
        HashMap<String, Object> resultat = new ManagedMap<>();
        if (clientRepository.existsByEmail(client.getEmail())) {
            resultat.put("message", "email existe deja!");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(resultat);
        } else {
            client.setMdp(this.bCryptPasswordEncoder.encode((client.getMdp())));
            Client user = clientRepository.save(client);
            return ResponseEntity.status(HttpStatus.CREATED).body(user);
        }
    }

    @RequestMapping(method = RequestMethod.GET)
    public List<Client> afficherClient() {
        return clientService.affichierClient();
    }


    @RequestMapping(method = RequestMethod.DELETE, value = "/{id}")
    public void supprimeClient(@PathVariable("id") Long id) {
        clientService.supprimerClient(id);
    }

    @RequestMapping(method = RequestMethod.GET, value = "/{id}")
    public Optional<Client> afficheClientById(@PathVariable("id") Long id) {
        return clientService.afficherClientById(id);
    }

    @RequestMapping(method = RequestMethod.PUT, value = "/{id}")
    public Client modifierClient(@RequestBody Client client, @PathVariable("id") Long id) {
        client.setMdp(this.bCryptPasswordEncoder.encode((client.getMdp())));
        Client user = clientRepository.save(client);
        Client saved = clientService.modifierClient(client);
        return saved;

    }
}