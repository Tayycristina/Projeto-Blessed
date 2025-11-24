package com.blessedsound.controller;

import com.blessedsound.entity.Administrador;
import com.blessedsound.repository.AdministradorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins="*")
public class AuthController {

    @Autowired
    private AdministradorRepository repo;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @PostMapping("/login")
    public String login(@RequestBody Administrador adm) {
        Optional<Administrador> a = repo.findByCpf(adm.getCpf());
        if(a.isEmpty()) return "cpf_incorreto";
        if(!encoder.matches(adm.getSenhaHash(), a.get().getSenhaHash())) return "senha_incorreta";
        return "ok";
    }
}
