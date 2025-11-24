package com.blessedsound.repository;

import com.blessedsound.entity.Cantico;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CanticoRepository extends JpaRepository<Cantico, Long> {
    List<Cantico> findByNomeMusicaContainingIgnoreCase(String nomeMusica);
    List<Cantico> findByNomeCantorContainingIgnoreCase(String nomeCantor);
}
