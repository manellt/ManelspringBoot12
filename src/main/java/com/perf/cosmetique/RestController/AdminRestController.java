package com.perf.cosmetique.RestController;

import com.perf.cosmetique.Entitie.Admin;
import com.perf.cosmetique.Repository.AdminRepository;
import com.perf.cosmetique.Service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/Admin")
@CrossOrigin("*")
public class AdminRestController {
    @Autowired
    AdminService adminService;
    BCryptPasswordEncoder bCryptPasswordEncoder=new BCryptPasswordEncoder();
    @Autowired
    AdminRepository adminRepository;
    @RequestMapping(method = RequestMethod.POST)
    ResponseEntity<?>ajouterAdmin(@RequestBody Admin admin) {
        HashMap<String, Object> result = new HashMap<>();
        if (adminRepository.existsByEmail(admin.getEmail())) {
            result.put("message", "email existe deja!");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(result);
        }
        else{
            admin.setMdp(this.bCryptPasswordEncoder.encode(admin.getMdp()));
            Admin user=adminRepository.save(admin);
            return ResponseEntity.status(HttpStatus.CREATED).body(user);
        }
    }
    @RequestMapping(method = RequestMethod.GET)
    public List<Admin> afficherAdmin(){
        return adminService.afficherAdmin();
    }


    @RequestMapping(method = RequestMethod.DELETE,value = "/{id}")
    public void supprimeAdmin(@PathVariable("id") Long id) {
        adminService.supprimerAdmin(id);
    }

    @RequestMapping(method = RequestMethod.GET,value = "/{id}")
    public Optional<Admin> afficheAdminById(@PathVariable("id") Long id)
    {
        return adminService.afficherAdminById(id);
    }

    @PutMapping("/{id}")
    public Admin modifierAdmin(@RequestBody Admin admin,
                               @PathVariable Long id) {

        Admin ancienAdmin = adminRepository.findById(id).orElse(null);

        if (ancienAdmin != null) {

            ancienAdmin.setNom(admin.getNom());
            ancienAdmin.setPrenom(admin.getPrenom());
            ancienAdmin.setEmail(admin.getEmail());

            ancienAdmin.setMdp(
                    bCryptPasswordEncoder.encode(admin.getMdp())
            );

            ancienAdmin.setRole(admin.getRole());

            return adminRepository.save(ancienAdmin);
        }

        return null;
    }

    }




