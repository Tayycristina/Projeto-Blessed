package com.blessedsound.controller;

import com.blessedsound.entity.Cantico;
import com.blessedsound.repository.CanticoRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;

@RestController
@RequestMapping("/canticos")
@CrossOrigin(origins="*")
public class CanticoController {

    @Autowired
    private CanticoRepository repo;

    @GetMapping
    public List<Cantico> listar() { return repo.findAll(); }

    @PostMapping
    public Cantico criar(@RequestBody Cantico c) { return repo.save(c); }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) { repo.deleteById(id); }
}
