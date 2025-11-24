package com.blessedsound.entity;

import javax.persistence.*;

@Entity
@Table(name = "CANTICO")
public class Cantico {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nomeCantor;
    private String nomeMusica;
    @Lob private String letra;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNomeCantor() { return nomeCantor; }
    public void setNomeCantor(String nomeCantor) { this.nomeCantor = nomeCantor; }
    public String getNomeMusica() { return nomeMusica; }
    public void setNomeMusica(String nomeMusica) { this.nomeMusica = nomeMusica; }
    public String getLetra() { return letra; }
    public void setLetra(String letra) { this.letra = letra; }
}
